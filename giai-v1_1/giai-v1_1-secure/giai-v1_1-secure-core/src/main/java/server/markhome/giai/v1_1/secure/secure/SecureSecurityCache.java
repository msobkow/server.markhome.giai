// Description: Java 25 Secure Security Cache Base Implementation

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.secure.secure;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.giai.v1_1.secure.securepub.ISecurePubSecurityService;
import server.markhome.giai.v1_1.secure.secureprot.ISecureProtSecurityService;
import server.markhome.giai.v1_1.secure.secureprot.ISecureProtSecurityControl;

/*
 *	The SecureSecurityCache is the base implementation of a security cache which is to be specialized
 *	by the JPA implementation to access the security tables directly through the JPA layer rather than going
 *	through the security layer (it wouldn't make sense for the cache to end up querying itself as to whether
 *	it is allowed to update itself.)
 *
 *	All other security cache implementations end up communicating with the JPA implementation in the end; the
 *	security web server and services with their security database. In practice, most will be running a
 *	SecurityCacheXxxClient where Xxx is the protocol name being used to communicate with a remote server (usually
 *	a web socket json messaging layer once coded.)
 *
 *	Only the security layer implements security caches; all other projects use them as-is from the layer jars
 *	of that project.
 */
abstract public class SecureSecurityCache implements ISecureSecurityControl, ISecureSecurityService
{
	private ConcurrentHashMap<CFDbKeyHash256,UserEntry> userById = new ConcurrentHashMap<>();
	private ConcurrentHashMap<String,UserEntry> userByLogin = new ConcurrentHashMap<>();

	/**
	 *	Construct a security cache instance.
	 *	There should only be one security cache instance in a service process, registered with the
	 *	ISecureSchema static methods accordingly so that all the code in process can find it.
	 */
	public SecureSecurityCache() {
	}

	/***** Backend methods to be implemented by concrete subclass */

	/**
	 *	Map the userLogin string to a userId DbKey.
	 *
	 *	@param userLogin 
	 *	@return null if the userLogin does not exist, is null, is empty, or is blank. Otherwise the DbKey for the user.
	 */
	public abstract CFDbKeyHash256 mapUserLoginToUserId(String userLogin);

	/**
	 *	Map the userId DbKey to the userLogin string.
	 *
	 *	@param userId
	 *	@return null if the userId does not exist or is null. Otherwise the userLogin for the user.
	 */
	public abstract String mapUserIdToUserLogin(CFDbKeyHash256 userId);

	/**
	 *	Probe the back-end SecRole*, SecTent* security tables, then the SecClus* security tables, and finally the SecSys* tables
	 *	in order until a probe authorizes the users access to the permission role or group.  The probed value is then "acquired" by
	 *	the cache and kept until it expires or is forgotten by the cache.
	 *
	 *	@param userId The user id for the SecUser object this query is for.
	 *	@param clusterId The cluster id of the cluster that contains the tenant being queried.
	 *	@param tenantId The tenant id being queried.
	 *	@param permissionName The name of the permission role or group being queried.
	 *
	 *	@return true if the user is a member of the tenant role or group, the equivalent cluster admin role or group, or the equivalent system admin role or group, otherwise false.
	 */
	public abstract boolean probeMemberOfTenantGroup(CFDbKeyHash256 userId, CFDbKeyHash256 clusterId, CFDbKeyHash256 tenantId, String permissionName);

	/**
	 *	Probe the back-end SecRole*, SecClus* security tables, and finally the SecSys* tables in order until a probe authorizes
	 *	the users access to the permission role or group.  The probed value is then "acquired" by the cache and kept until it
	 *	expires or is forgotten by the cache.
	 *
	 *	@param userId The user id for the SecUser object this query is for.
	 *	@param clusterId The cluster id of the cluster that contains the tenant being queried.
	 *	@param permissionName The name of the permission role or group being queried.
	 *
	 *	@return true if the user is a member of the tenant role or group, the equivalent cluster admin role or group, or the equivalent system admin role or group, otherwise false.
	 */
	public abstract boolean probeMemberOfClusterGroup(CFDbKeyHash256 userId, CFDbKeyHash256 clusterId, String permissionName);

	/**
	 *	Probe the back-end SecRole*, and SecSys* tables until a probe authorizes the users access to the permission role or group.
	 *	The probed value is then "acquired" by the cache and kept until it expires or is forgotten by the cache.
	 *
	 *	@param userId The user id for the SecUser object this query is for.
	 *	@param permissionName The name of the permission role or group being queried.
	 *
	 *	@return true if the user is a member of the tenant role or group, the equivalent cluster admin role or group, or the equivalent system admin role or group, otherwise false.
	 */
	public abstract boolean probeMemberOfSystemGroup(CFDbKeyHash256 userId, String permissionName);

	/***** ISecureSecurityService implementation */

	/**
	 *	Probe the SecRole*, SecTent* security tables, then the SecClus* security tables, and finally the SecSys* tables
	 *	in order until a probe authorizes the users access to the permission role or group. There is no need to invoke
	 *	isMemberOfClusterGroup() or isMemberOfSystemGroup() if you invoke this method.
	 *
	 *	@param userLogin The login id from the SecUser object for the user this query is for.
	 *	@param clusterId The cluster id of the cluster that contains the tenant being queried.
	 *	@param tenantId The tenant id being queried.
	 *	@param permissionName The name of the permission role or group being queried.
	 *
	 *	@return true if the user is a member of the tenant role or group, the equivalent cluster admin role or group, or the equivalent system admin role or group, otherwise false.
	 */
	@Override
	public boolean isMemberOfTenantGroup(String userLogin, CFDbKeyHash256 clusterId, CFDbKeyHash256 tenantId, String permissionName) {
		UserEntry entry = resolveUserEntry(userLogin);
		if( entry == null ) {
			return( false );
		}
		return( entry.isMemberOfTenantGroup(clusterId, tenantId, permissionName) );
	}

	/**
	 *	Probe the SecRole*, SecTent* security tables, then the SecClus* security tables, and finally the SecSys* tables
	 *	in order until a probe authorizes the users access to the permission role or group. There is no need to invoke
	 *	isMemberOfClusterGroup() or isMemberOfSystemGroup() if you invoke this method.
	 *
	 *	@param userId The user id for the SecUser object this query is for.
	 *	@param clusterId The cluster id of the cluster that contains the tenant being queried.
	 *	@param tenantId The tenant id being queried.
	 *	@param permissionName The name of the permission role or group being queried.
	 *
	 *	@return true if the user is a member of the tenant role or group, the equivalent cluster admin role or group, or the equivalent system admin role or group, otherwise false.
	 */
	@Override
	public boolean isMemberOfTenantGroup(CFDbKeyHash256 userId, CFDbKeyHash256 clusterId, CFDbKeyHash256 tenantId, String permissionName) {
		UserEntry entry = resolveUserEntry(userId);
		if( entry == null ) {
			return( false );
		}
		return( entry.isMemberOfTenantGroup(clusterId, tenantId, permissionName) );
	}

	/**
	 *	Probe the SecRole*, SecClus* security tables, and then the SecSys* tables until a probe authorizes the users access
	 *	to the permission role or group as a cluster or system admin. There is no need to invoke isMemberOfSystemGroup()
	 *	if you invoke this method.
	 *
	 *	@param userLogin The login id from the SecUser object for the user this query is for.
	 *	@param clusterId The cluster id being queried.
	 *	@param permissionName The name of the permission role or group being queried.
	 *
	 *	@return true if the user is a member of the cluster role or group or the equivalent system admin role or group, otherwise false.
	 */
	@Override
	public boolean isMemberOfClusterGroup(String userLogin, CFDbKeyHash256 clusterId, String permissionName) {
		UserEntry entry = resolveUserEntry(userLogin);
		if( entry == null ) {
			return( false );
		}
		return( entry.isMemberOfClusterGroup(clusterId, permissionName) );
	}

	/**
	 *	Probe the SecRole*, SecClus* security tables, and then the SecSys* tables until a probe authorizes the users access
	 *	to the permission role or group as a cluster or system admin. There is no need to invoke isMemberOfSystemGroup()
	 *	if you invoke this method.
	 *
	 *	@param userId The user id for the SecUser object this query is for.
	 *	@param clusterId The cluster id being queried.
	 *	@param permissionName The name of the permission role or group being queried.
	 *
	 *	@return true if the user is a member of the cluster role or group or the equivalent system admin role or group, otherwise false.
	 */
	@Override
	public boolean isMemberOfClusterGroup(CFDbKeyHash256 userId, CFDbKeyHash256 clusterId, String permissionName) {
		UserEntry entry = resolveUserEntry(userId);
		if( entry == null ) {
			return( false );
		}
		return( entry.isMemberOfClusterGroup(clusterId, permissionName) );
	}

	/**
	 *	Probe the SecRole*, SecSys* tables for authorization of the users access to the permission role or group as a system admin.
	 *
	 *	@param userLogin The login id from the SecUser object for the user this query is for
	 *	@param permissionName The name of the permission role or group being queried.
	 *
	 *	@return true if the user is a member of the specified system role or group, otherwise false.
	 */
	@Override
	public boolean isMemberOfSystemGroup(String userLogin, String permissionName) {
		UserEntry entry = resolveUserEntry(userLogin);
		if( entry == null ) {
			return( false );
		}
		return( entry.isMemberOfSystemGroup(permissionName) );
	}

	/**
	 *	Probe the SecRole*, SecSys* tables for authorization of the users access to the permission role or group as a system admin.
	 *
	 *	@param userId The user id for the SecUser object this query is for.
	 *	@param permissionName The name of the permission role or group being queried.
	 *
	 *	@return true if the user is a member of the specified system role or group, otherwise false.
	 */
	@Override
	public boolean isMemberOfSystemGroup(CFDbKeyHash256 userId, String permissionName) {
		UserEntry entry = resolveUserEntry(userId);
		if( entry == null ) {
			return( false );
		}
		return( entry.isMemberOfSystemGroup(permissionName) );
	}

	/**
	 *	Register a SecurityControl implementation as an interested listener to receive propagation of the forget commands filtered by their
	 *	intersection with information in this cache.
	 *
	 *	@param securityControl If you can't control it, you can't register it.
	 *
	 *	@return true if a new interest registration was established, false if the interest had been previously established.
	 */
	@Override
	public boolean registerInterest(ISecureProtSecurityControl securityControl) {
		throw new CFNotImplementedYetException(getClass(), "registerInterest");
	}

	/**
	 *	Remove a SecurityControl implementation from the registered list of listeners.
	 *
	 *	@param securityControl If you can't control it, you can't register it.
	 *
	 *	@return true if the security control was removed, false if it was not found.
	 */
	@Override
	public boolean forgetInterest(ISecureProtSecurityControl securityControl) {
		throw new CFNotImplementedYetException(getClass(), "forgetInterest");
	}

	/**
	 *	Did the specified SecurityControl register interest in filtered forget commands?
	 *
	 *	@param securityControl If you can't control it, you can't register it.
	 *
	 *	@return true if the SecurityControl is in the interest registration list, otherwise false.
	 */
	@Override
	public boolean isInterested(ISecureProtSecurityControl securityControl) {
		throw new CFNotImplementedYetException(getClass(), "isInterested");
	}

	/**
	 *	Forget all interest registrations; use with EXTREME CAUTION.
	 */
	@Override
	public void forgetAllInterests() {
		throw new CFNotImplementedYetException(getClass(), "forgetAllInterests");
	}

	/***** ISecureSecurityControl implementation */

	/**
	 *	Forget about the specified lists of objects.  Any null arguments are presumed to imply empty sets.
	 *	Caches keep concurrent hash maps of user login strings and user ids mapped to a common internal
	 *	userinfo object that maintains the caches for the user, one each for the system, the cluster, and
	 *	the tenant security probes. Each such cache is a map by permission name string.  For the system
	 *	cache, this map has Boolean data for the true/false state of the cached permission.  For the cluster
	 *	cache, this map has a sub-map of cluster ids which reference the Booleans.  Similarly, the tenant id
	 *	sub-maps reference Booleans.
	 *
	 *	The userinfo objects also track the last time the user's security information was queried, allowing for
	 *	a pruning scan to automatically expire stale, unused data should the user wander away from their sessions.
	 *
	 *	There is no "global" cache of default permissions applying to all users or anything like that, just per-user permission
	 *	caching.
	 *
	 *	@param userLogins List of user login id strings to forget about.
	 *	@param userIds List of user ids to forget about.
	 *	@param clusterIds List of cluster ids to forget about.
	 *	@param tenantIds List of tenant ids to forget about.
	 *	@param permissionNames List of permission name strings
	 */
	public void forgetAbout(List<String> userLogins,
		List<CFDbKeyHash256> userIds,
		List<CFDbKeyHash256> clusterIds,
		List<CFDbKeyHash256> tenantIds,
		List<String> permissionNames)
	{
		throw new CFNotImplementedYetException(getClass(), "forgetAbout");
	}

	/**
	 *	Forget about everything; reset the controlled cache.  Does not forget interest registrations.
	 */
	public void forgetAll() {
		throw new CFNotImplementedYetException(getClass(), "forgetAll");
	}

	/***** Internal Implementation Classes And Methods *****/

	private UserEntry resolveUserEntry(String userLogin) {
		if (userLogin == null || userLogin.isEmpty() || userLogin.isBlank()) {
			return( null );
		}
		UserEntry entry = userByLogin.get(userLogin);
		if (entry == null) {
			CFDbKeyHash256 userId = mapUserLoginToUserId(userLogin);
			if (userId != null && !userId.isNull()) {
				entry = new UserEntry();
				entry.userId = userId;
				entry.userLogin = userLogin;
				entry.acquiredMillis = System.currentTimeMillis();
				entry.lastUsedMillis = entry.acquiredMillis;
				userByLogin.putIfAbsent(entry.userLogin, entry);
				entry = userByLogin.get(userLogin);
				userById.putIfAbsent(entry.userId, entry);
			}
		}
		return( entry );
	}

	private UserEntry resolveUserEntry(CFDbKeyHash256 userId) {
		if (userId == null || userId.isNull()) {
			return( null );
		}
		UserEntry entry = userById.get(userId);
		if (entry == null) {
			String userLogin = mapUserIdToUserLogin(userId);
			if (userLogin != null && !userLogin.isEmpty()) {
				entry = new UserEntry();
				entry.userId = userId;
				entry.userLogin = userLogin;
				entry.acquiredMillis = System.currentTimeMillis();
				entry.lastUsedMillis = entry.acquiredMillis;
				userByLogin.putIfAbsent(entry.userLogin, entry);
				entry = userByLogin.get(userLogin);
				userById.putIfAbsent(entry.userId, entry);
			}
		}
		return( entry );
	}

	class UserEntry {
		CFDbKeyHash256 userId;
		String userLogin;
		long acquiredMillis;
		long lastUsedMillis;
		ConcurrentHashMap<String,SysPermission> sysPerms = new ConcurrentHashMap<>();
		ConcurrentHashMap<String,KeyedPermission> clusPerms = new ConcurrentHashMap<>();
		ConcurrentHashMap<String,KeyedPermission> tentPerms = new ConcurrentHashMap<>();

		boolean isMemberOfTenantGroup(CFDbKeyHash256 clusterId, CFDbKeyHash256 tenantId, String permissionName) {
			KeyedPermission keyperm = tentPerms.get(permissionName);
			if (keyperm == null) {
				boolean result = probeMemberOfTenantGroup(userId, clusterId, tenantId, permissionName);
				keyperm = new KeyedPermission();
				keyperm.permissionName = permissionName;
				keyperm.acquiredMillis = System.currentTimeMillis();
				keyperm.lastUsedMillis = System.currentTimeMillis();
				tentPerms.putIfAbsent(keyperm.permissionName, keyperm);
				keyperm = tentPerms.get(permissionName);
				Boolean val = keyperm.keyMap.get(tenantId);
				if (val == null) {
					keyperm.keyMap.putIfAbsent(tenantId, result);
					val = keyperm.keyMap.get(tenantId);
				}
				lastUsedMillis = System.currentTimeMillis();
				return (val);
			}
			else {
				Boolean val = keyperm.keyMap.get(tenantId);
				if (val == null) {
					boolean result = probeMemberOfTenantGroup(userId, clusterId, tenantId, permissionName);
					keyperm.keyMap.putIfAbsent(tenantId, result);
					val = keyperm.keyMap.get(tenantId);
				}
				keyperm.lastUsedMillis = System.currentTimeMillis();
				lastUsedMillis = System.currentTimeMillis();
				return (val);
			}
		}

		boolean isMemberOfClusterGroup(CFDbKeyHash256 clusterId, String permissionName) {
			KeyedPermission keyperm = clusPerms.get(permissionName);
			if (keyperm == null) {
				boolean result = probeMemberOfClusterGroup(userId, clusterId, permissionName);
				keyperm = new KeyedPermission();
				keyperm.permissionName = permissionName;
				keyperm.acquiredMillis = System.currentTimeMillis();
				keyperm.lastUsedMillis = System.currentTimeMillis();
				clusPerms.putIfAbsent(keyperm.permissionName, keyperm);
				keyperm = clusPerms.get(permissionName);
				Boolean val = keyperm.keyMap.get(clusterId);
				if (val == null) {
					keyperm.keyMap.putIfAbsent(clusterId, result);
					val = keyperm.keyMap.get(clusterId);
				}
				lastUsedMillis = System.currentTimeMillis();
				return (val);
			}
			else {
				Boolean val = keyperm.keyMap.get(clusterId);
				if (val == null) {
					boolean result = probeMemberOfClusterGroup(userId, clusterId, permissionName);
					keyperm.keyMap.putIfAbsent(clusterId, result);
					val = keyperm.keyMap.get(clusterId);
				}
				keyperm.lastUsedMillis = System.currentTimeMillis();
				lastUsedMillis = System.currentTimeMillis();
				return (val);
			}
		}

		boolean isMemberOfSystemGroup(String permissionName) {
			SysPermission sysperm = sysPerms.get(permissionName);
			if (sysperm == null) {
				boolean result = probeMemberOfSystemGroup(userId, permissionName);
				sysperm = new SysPermission();
				sysperm.permissionName = permissionName;
				sysperm.acquiredMillis = System.currentTimeMillis();
				sysperm.lastUsedMillis = sysperm.acquiredMillis;
				sysperm.granted = result;
				sysPerms.putIfAbsent(sysperm.permissionName, sysperm);
				sysperm = sysPerms.get(permissionName);
			}
			else {
				sysperm.lastUsedMillis = System.currentTimeMillis();
			}
			lastUsedMillis = System.currentTimeMillis();
			return( sysperm.granted );
		}
	}

	class PermissioCFCore {
		String permissionName; // key
		long acquiredMillis;
		long lastUsedMillis;
	}

	class SysPermission extends PermissioCFCore {
		boolean granted;
	}

	class KeyedPermission extends PermissioCFCore {
		ConcurrentHashMap<CFDbKeyHash256,Boolean> keyMap = new ConcurrentHashMap<>();
	}
}
