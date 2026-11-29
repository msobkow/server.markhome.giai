// Description: Java 25 interface for a GiKb schema.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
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

package server.markhome.giai.v1_1.gikb.gikb;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.math.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import java.util.concurrent.atomic.*;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.GiKbBuffSchema;
import server.markhome.giai.v1_1.gikb.gikb.buff.GiKbBuffFactoryService;

public interface IGiKbSchema
{
	public static final String SCHEMA_NAME = "GiKb";
	public static final String DBSCHEMA_NAME = "GiKb11";
	static final AtomicReference<ApplicationContext> arApplicationContext = new AtomicReference<>(null);
	public static final GiKbPubTableData TABLE_DATA[] = {new GiKbPubTableData("GiKb", "Cluster", null, false, false, "System", "Public"),
		new GiKbPubTableData("GiKb", "DefClass", null, false, false, "None", "Public"),
		new GiKbPubTableData("GiKb", "GelCache", null, false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelInstruction", null, false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelIterator", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelSpread", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelPop", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelPrefixLine", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelReference", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelCall", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelSequence", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelExecutable", "GelSequence", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelSwitch", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelBoilerplate", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelError", "GelBoilerplate", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelBuiltin", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelConstrain", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelCounter", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelExpansion", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelModifier", "GelInstruction", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GelSwitchLimb", null, false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GenItem", null, false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GenIterator", "GenItem", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GenReference", "GenItem", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GenRule", "GenItem", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GenTrunc", "GenRule", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GenFile", "GenRule", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "GenBind", "GenItem", false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "HostNode", null, false, false, "Cluster", "Public"),
		new GiKbPubTableData("GiKb", "RuleCart", null, false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "RuleType", null, false, false, "None", "Public"),
		new GiKbPubTableData("GiKb", "SecApp", null, false, false, "Cluster", "Public"),
		new GiKbPubTableData("GiKb", "SecDevice", null, false, false, "System", "Public"),
		new GiKbPubTableData("GiKb", "SecForm", null, false, false, "Cluster", "Public"),
		new GiKbPubTableData("GiKb", "SecGroup", null, false, false, "Cluster", "Public"),
		new GiKbPubTableData("GiKb", "SecGroupForm", null, false, false, "Cluster", "Public"),
		new GiKbPubTableData("GiKb", "SecGrpInc", null, false, false, "Cluster", "Public"),
		new GiKbPubTableData("GiKb", "SecGrpMemb", null, false, false, "Cluster", "Public"),
		new GiKbPubTableData("GiKb", "SecSession", null, false, false, "System", "Public"),
		new GiKbPubTableData("GiKb", "SecUser", null, false, false, "System", "Public"),
		new GiKbPubTableData("GiKb", "SysCluster", null, false, false, "System", "Public"),
		new GiKbPubTableData("GiKb", "TSecGroup", null, false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "TSecGrpInc", null, false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "TSecGrpMemb", null, false, false, "Tenant", "Public"),
		new GiKbPubTableData("GiKb", "Tenant", null, false, false, "System", "Public"),
		new GiKbPubTableData("GiKb", "Tool", null, false, false, "None", "Public"),
		new GiKbPubTableData("GiKb", "ToolSet", null, false, false, "None", "Public")};
	public static final AtomicReference<GiKbPubTableData[]> consolidatedTableData = new AtomicReference<>(null);
	public static final GiKbPubRoleInfo ROLE_INFO[] = {};
	public static final AtomicReference<GiKbPubRoleInfo[]> consolidatedRoleInfo = new AtomicReference<>(null);

	public static GiKbPubTableData[] getTableData() {
		return TABLE_DATA;
	}

	public static GiKbPubTableData[] getConsolidatedTableData() {
		if (consolidatedTableData.get() == null) {
			ArrayList<GiKbPubTableData> lst = new ArrayList<>();
			for( GiKbPubTableData data: TABLE_DATA) {
				lst.add(data);
			}
			GiKbPubTableData arr[] = new GiKbPubTableData[lst.size()];
			int idx = 0;
			for(GiKbPubTableData data: lst) {
				arr[idx++] = data;
			}
			consolidatedTableData.compareAndSet(null, arr);
		}
		return(consolidatedTableData.get());
	}

	public static GiKbPubRoleInfo[] getRoleInfo() {
		return ROLE_INFO;
	}

	public static GiKbPubRoleInfo[] getConsolidatedRoleInfo() {
		if (consolidatedRoleInfo.get() == null) {
			ArrayList<GiKbPubRoleInfo> lst = new ArrayList<>();
			for( GiKbPubRoleInfo info: ROLE_INFO) {
				lst.add(info);
			}
			// Dependency order is the natural order of role info comparison
			lst.sort(new GiKbPubRoleInfoDependencyComparator());
			GiKbPubRoleInfo arr[] = new GiKbPubRoleInfo[lst.size()];
			int idx = 0;
			for(GiKbPubRoleInfo info: lst) {
				arr[idx++] = info;
			}
			consolidatedRoleInfo.compareAndSet(null, arr);
		}
		return(consolidatedRoleInfo.get());
	}

	public default void setApplicationContext(final ApplicationContext applicationContext) throws BeansException {
		arApplicationContext.compareAndSet(arApplicationContext.get(), applicationContext);
	}

	public static ApplicationContext getApplicationContext() {
		return( arApplicationContext.get() );
	}

	public static interface BackingRecConstructor {
		public Object instantiate();
	}
	
	public static class ClassMapEntry {
		final String schemaName;
		final String tableName;
		final int backingClassCode;
		int runtimeClassCode;
		BackingRecConstructor cbRecConstructor;
		
		public ClassMapEntry(String schemaName, String tableName, int backingClassCode) {
			this.schemaName = schemaName;
			this.tableName = tableName;
			this.backingClassCode = backingClassCode;
			runtimeClassCode = 0;
			cbRecConstructor = null;
		}
		
		public String getSchemaName() { return schemaName; }
		public String getTableName() { return tableName; }
		public int getBackingClassCode() { return backingClassCode; }

		public int getRuntimeClassCode() { return runtimeClassCode; }
		public void setRuntimeClassCode(int runtimeClassCode) { this.runtimeClassCode = runtimeClassCode; }
		
		public BackingRecConstructor getBackingRecConstructor() { return cbRecConstructor; }
		public void setBackingRecConstructor(BackingRecConstructor backingRecConstructor) { this.cbRecConstructor = backingRecConstructor; }
	}

		final static ArrayList<IGiKbSchema.ClassMapEntry> entries = new ArrayList<>();
		final static HashMap<Integer,IGiKbSchema.ClassMapEntry> mapBackingClassCodeToEntry = new HashMap<>();
		final static HashMap<Integer,IGiKbSchema.ClassMapEntry> mapRuntimeClassCodeToEntry = new HashMap<>();
		final static AtomicReference<IGiKbSchema> backingGiKb = new AtomicReference<>();
	final static AtomicReference<IGiKbAuthorizationCallback> authorizationCallback = new AtomicReference<>();
	
	public static IGiKbAuthorizationCallback getAuthorizationCallback() {
		IGiKbAuthorizationCallback retval = authorizationCallback.get();
		if (retval == null) {
			throw new CFNullArgumentException(IGiKbSchema.class, "getAuthorizationCallback", 0, "authorizationCallback.get()");
		}
		return( retval );
	}
	
	public static void setAuthorizationCallback(IGiKbAuthorizationCallback callback) {
		if (callback == null) {
			throw new CFNullArgumentException(IGiKbSchema.class, "setAuthorizationCallback", 0, "callback");
		}
		authorizationCallback.set(callback);
	}

	final static AtomicReference<IGiKbSecurityControl> securityControl = new AtomicReference<>();
	
	public static IGiKbSecurityService getSecurityService() {
		IGiKbSecurityService retval = securityControl.get();
		if (retval == null) {
			throw new CFNullArgumentException(IGiKbSchema.class, "getSecurityService", 0, "securityControl.get()");
		}
		return( retval );
	}
	
	public static IGiKbSecurityControl getSecurityControl() {
		IGiKbSecurityControl retval = securityControl.get();
		if (retval == null) {
			throw new CFNullArgumentException(IGiKbSchema.class, "getSecurityService", 0, "securityControl.get()");
		}
		return( retval );
	}
	
	public static void setSecurityControl(IGiKbSecurityControl control) {
		if (control == null) {
			throw new CFNullArgumentException(IGiKbSchema.class, "setSecurityControl", 0, "control");
		}
		securityControl.set(control);
	}

	static final AtomicReference<CFDbKeyHash256> sysClusterId = new AtomicReference<>();
	static final AtomicReference<CFDbKeyHash256> sysTenantId = new AtomicReference<>();
	static final AtomicReference<CFDbKeyHash256> systemId = new AtomicReference<>();

	public static String getPasswordHash(String pw) {
		if (pw == null || pw.isEmpty()) {
			throw new CFNullArgumentException(IGiKbSchema.class, "getPasswordHash", 1, "pw");
		}
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-512");
            byte[] bytes = md.digest(pw.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bytes.length; i++) {
                sb.append(Integer.toString((bytes[i] & 0xff) + 0x100, 16).substring(1));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
	}

	public static CFDbKeyHash256 getSysClusterId() {
		return (sysClusterId.get());
	}

	public static void setSysClusterId(CFDbKeyHash256 argClusterId) {
		if (argClusterId == null || argClusterId.isNull()) {
			throw new CFNullArgumentException(IGiKbSchema.class, "setSysClusterId", 1, "argClusterId");
		}
		CFDbKeyHash256 oldid = sysClusterId.get();
		if (oldid == null) {
			sysClusterId.compareAndSet(null, argClusterId);
		}
		else if (oldid.isNull()) {
			sysClusterId.compareAndSet(oldid, argClusterId);
		}
		else {
			throw new CFInvalidArgumentException(IGiKbSchema.class, "setSysClusterId", "sysClusterId has already been set", "sysClusterId has already been set");
		}
	}

	public static CFDbKeyHash256 getSysTenantId() {
		return (sysTenantId.get());
	}

	public static void setSysTenantId(CFDbKeyHash256 argTenantId) {
		if (argTenantId == null || argTenantId.isNull()) {
			throw new CFNullArgumentException(IGiKbSchema.class, "setSysTenantId", 1, "argTenantId");
		}
		CFDbKeyHash256 oldid = sysTenantId.get();
		if (oldid == null) {
			sysTenantId.compareAndSet(null, argTenantId);
		}
		else if (oldid.isNull()) {
			sysTenantId.compareAndSet(oldid, argTenantId);
		}
		else {
			throw new CFInvalidArgumentException(IGiKbSchema.class, "setSysTenantId", "sysTenantId has already been set", "sysTenantId has already been set");
		}
	}

	public static CFDbKeyHash256 getSystemId() {
		return (systemId.get());
	}

	public static void setSystemId(CFDbKeyHash256 argSystemId) {
		if (argSystemId == null || argSystemId.isNull()) {
			throw new CFNullArgumentException(IGiKbSchema.class, "setSystemId", 1, "argSystemId");
		}
		CFDbKeyHash256 oldid = systemId.get();
		if (oldid == null) {
			systemId.compareAndSet(null, argSystemId);
		}
		else if (oldid.isNull()) {
			systemId.compareAndSet(oldid, argSystemId);
		}
		else {
			throw new CFInvalidArgumentException(IGiKbSchema.class, "setSystemId", "systemId has already been set", "systemId has already been set");
		}
	}

		public static IGiKbSchema getBackingGiKb() {
			return( IGiKbSchema.backingGiKb.get() );
		}
		
		public static void setBackingGiKb(IGiKbSchema backingSchema) {
			IGiKbSchema.backingGiKb.set(backingSchema);
		}
		
		public IGiKbSchema getGiKbSchema();
		public void setGiKbSchema(IGiKbSchema schema);

		public static int doInitClassMapEntries(int value) {
			if (IGiKbSchema.entries.isEmpty()) {
				IGiKbSchema.ClassMapEntry entry;
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "Cluster", IGiKbCluster.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "HostNode", IGiKbHostNode.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "SecApp", IGiKbSecApp.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "SecDevice", IGiKbSecDevice.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "SecForm", IGiKbSecForm.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "SecGroup", IGiKbSecGroup.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "SecGroupForm", IGiKbSecGroupForm.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "SecGrpInc", IGiKbSecGrpInc.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "SecGrpMemb", IGiKbSecGrpMemb.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "SecSession", IGiKbSecSession.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "SecUser", IGiKbSecUser.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "SysCluster", IGiKbSysCluster.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "Tenant", IGiKbTenant.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "TSecGroup", IGiKbTSecGroup.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "TSecGrpInc", IGiKbTSecGrpInc.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "TSecGrpMemb", IGiKbTSecGrpMemb.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "DefClass", IGiKbDefClass.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelCache", IGiKbGelCache.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelInstruction", IGiKbGelInstruction.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelIterator", IGiKbGelIterator.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelSpread", IGiKbGelSpread.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelPop", IGiKbGelPop.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelPrefixLine", IGiKbGelPrefixLine.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelReference", IGiKbGelReference.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelCall", IGiKbGelCall.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelSequence", IGiKbGelSequence.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelSwitch", IGiKbGelSwitch.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelSwitchLimb", IGiKbGelSwitchLimb.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GenItem", IGiKbGenItem.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GenIterator", IGiKbGenIterator.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GenReference", IGiKbGenReference.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GenRule", IGiKbGenRule.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GenTrunc", IGiKbGenTrunc.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "RuleCart", IGiKbRuleCart.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "RuleType", IGiKbRuleType.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "Tool", IGiKbTool.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "ToolSet", IGiKbToolSet.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelBoilerplate", IGiKbGelBoilerplate.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelError", IGiKbGelError.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelBuiltin", IGiKbGelBuiltin.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelConstrain", IGiKbGelConstrain.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelCounter", IGiKbGelCounter.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelExecutable", IGiKbGelExecutable.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelExpansion", IGiKbGelExpansion.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GelModifier", IGiKbGelModifier.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GenBind", IGiKbGenBind.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				entry = new IGiKbSchema.ClassMapEntry(IGiKbSchema.SCHEMA_NAME, "GenFile", IGiKbGenFile.CLASS_CODE);
				IGiKbSchema.entries.add(entry);
				for( IGiKbSchema.ClassMapEntry cur: IGiKbSchema.entries) {
					cur.setRuntimeClassCode(value++);
				}
				IGiKbSchema.mapBackingClassCodeToEntry.clear();
				IGiKbSchema.mapRuntimeClassCodeToEntry.clear();
				for( IGiKbSchema.ClassMapEntry cur: IGiKbSchema.entries) {
					IGiKbSchema.mapBackingClassCodeToEntry.put(cur.getBackingClassCode(), cur);
					IGiKbSchema.mapRuntimeClassCodeToEntry.put(cur.getRuntimeClassCode(), cur);
				}
			}
			return(value);
		}
		
		public static IGiKbSchema.ClassMapEntry getClassMapByBackingClassCode(int code) {
			IGiKbSchema.ClassMapEntry entry;
			entry = IGiKbSchema.mapBackingClassCodeToEntry.get(code);
			if (entry != null) {
				return( entry );
			}
			return( null );
		}
		
		public static IGiKbSchema.ClassMapEntry getClassMapByRuntimeClassCode(int code) {
			IGiKbSchema.ClassMapEntry entry;
			entry = IGiKbSchema.mapRuntimeClassCodeToEntry.get(code);
			if (entry != null) {
				return( entry );
			}
			return( null );
		}
		
		public int initClassMapEntries(int value);
		public void wireRecConstructors();
		public void wireTableTableInstances();

	/**
	 *	Allocate a new schema instance.
	 *
	 *	@return	A new IGiKbSchema instance.
	 */
	public IGiKbSchema newSchema();

	/**
	 *	Get the next DefClassIdGen identifier.
	 *
	 *	@return	The next DefClassIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public short nextDefClassIdGen();

	/**
	 *	Get the next RuleTypeIdGen identifier.
	 *
	 *	@return	The next RuleTypeIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public short nextRuleTypeIdGen();

	/**
	 *	Get the next ToolIdGen identifier.
	 *
	 *	@return	The next ToolIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public short nextToolIdGen();

	/**
	 *	Get the next ToolSetIdGen identifier.
	 *
	 *	@return	The next ToolSetIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public short nextToolSetIdGen();

	/**
	 *	Get the next ClusterIdGen identifier.
	 *
	 *	@return	The next ClusterIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public long nextClusterIdGen();

	/**
	 *	Get the next TenantIdGen identifier.
	 *
	 *	@return	The next TenantIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public long nextTenantIdGen();

	/**
	 *	Get the next SecSessionIdGen identifier.
	 *
	 *	@return	The next SecSessionIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public UUID nextSecSessionIdGen();

	/**
	 *	Get the next SecUserIdGen identifier.
	 *
	 *	@return	The next SecUserIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public UUID nextSecUserIdGen();

	/**
	 *	Get the factory for GiKb data objects.
	 */
	public IGiKbFactory getGiKbFactory();

	/**
	 *	Get the buffer factory for GiKb data buffers.
	 */
	public GiKbBuffFactoryService getGiKbBuffFactory();

	/**
	 *	Get the Cluster Table interface for the schema.
	 *
	 *	@return	The Cluster Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbClusterTable getTableCluster();

	/**
	 *	Get the DefClass Table interface for the schema.
	 *
	 *	@return	The DefClass Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbDefClassTable getTableDefClass();

	/**
	 *	Get the GelBoilerplate Table interface for the schema.
	 *
	 *	@return	The GelBoilerplate Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelBoilerplateTable getTableGelBoilerplate();

	/**
	 *	Get the GelBuiltin Table interface for the schema.
	 *
	 *	@return	The GelBuiltin Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelBuiltinTable getTableGelBuiltin();

	/**
	 *	Get the GelCache Table interface for the schema.
	 *
	 *	@return	The GelCache Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelCacheTable getTableGelCache();

	/**
	 *	Get the GelCall Table interface for the schema.
	 *
	 *	@return	The GelCall Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelCallTable getTableGelCall();

	/**
	 *	Get the GelConstrain Table interface for the schema.
	 *
	 *	@return	The GelConstrain Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelConstrainTable getTableGelConstrain();

	/**
	 *	Get the GelCounter Table interface for the schema.
	 *
	 *	@return	The GelCounter Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelCounterTable getTableGelCounter();

	/**
	 *	Get the GelError Table interface for the schema.
	 *
	 *	@return	The GelError Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelErrorTable getTableGelError();

	/**
	 *	Get the GelExecutable Table interface for the schema.
	 *
	 *	@return	The GelExecutable Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelExecutableTable getTableGelExecutable();

	/**
	 *	Get the GelExpansion Table interface for the schema.
	 *
	 *	@return	The GelExpansion Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelExpansionTable getTableGelExpansion();

	/**
	 *	Get the GelInstruction Table interface for the schema.
	 *
	 *	@return	The GelInstruction Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelInstructionTable getTableGelInstruction();

	/**
	 *	Get the GelIterator Table interface for the schema.
	 *
	 *	@return	The GelIterator Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelIteratorTable getTableGelIterator();

	/**
	 *	Get the GelModifier Table interface for the schema.
	 *
	 *	@return	The GelModifier Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelModifierTable getTableGelModifier();

	/**
	 *	Get the GelPop Table interface for the schema.
	 *
	 *	@return	The GelPop Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelPopTable getTableGelPop();

	/**
	 *	Get the GelPrefixLine Table interface for the schema.
	 *
	 *	@return	The GelPrefixLine Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelPrefixLineTable getTableGelPrefixLine();

	/**
	 *	Get the GelReference Table interface for the schema.
	 *
	 *	@return	The GelReference Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelReferenceTable getTableGelReference();

	/**
	 *	Get the GelSequence Table interface for the schema.
	 *
	 *	@return	The GelSequence Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelSequenceTable getTableGelSequence();

	/**
	 *	Get the GelSpread Table interface for the schema.
	 *
	 *	@return	The GelSpread Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelSpreadTable getTableGelSpread();

	/**
	 *	Get the GelSwitch Table interface for the schema.
	 *
	 *	@return	The GelSwitch Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelSwitchTable getTableGelSwitch();

	/**
	 *	Get the GelSwitchLimb Table interface for the schema.
	 *
	 *	@return	The GelSwitchLimb Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGelSwitchLimbTable getTableGelSwitchLimb();

	/**
	 *	Get the GenBind Table interface for the schema.
	 *
	 *	@return	The GenBind Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGenBindTable getTableGenBind();

	/**
	 *	Get the GenFile Table interface for the schema.
	 *
	 *	@return	The GenFile Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGenFileTable getTableGenFile();

	/**
	 *	Get the GenItem Table interface for the schema.
	 *
	 *	@return	The GenItem Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGenItemTable getTableGenItem();

	/**
	 *	Get the GenIterator Table interface for the schema.
	 *
	 *	@return	The GenIterator Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGenIteratorTable getTableGenIterator();

	/**
	 *	Get the GenReference Table interface for the schema.
	 *
	 *	@return	The GenReference Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGenReferenceTable getTableGenReference();

	/**
	 *	Get the GenRule Table interface for the schema.
	 *
	 *	@return	The GenRule Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGenRuleTable getTableGenRule();

	/**
	 *	Get the GenTrunc Table interface for the schema.
	 *
	 *	@return	The GenTrunc Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbGenTruncTable getTableGenTrunc();

	/**
	 *	Get the HostNode Table interface for the schema.
	 *
	 *	@return	The HostNode Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbHostNodeTable getTableHostNode();

	/**
	 *	Get the RuleCart Table interface for the schema.
	 *
	 *	@return	The RuleCart Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbRuleCartTable getTableRuleCart();

	/**
	 *	Get the RuleType Table interface for the schema.
	 *
	 *	@return	The RuleType Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbRuleTypeTable getTableRuleType();

	/**
	 *	Get the SecApp Table interface for the schema.
	 *
	 *	@return	The SecApp Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbSecAppTable getTableSecApp();

	/**
	 *	Get the SecDevice Table interface for the schema.
	 *
	 *	@return	The SecDevice Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbSecDeviceTable getTableSecDevice();

	/**
	 *	Get the SecForm Table interface for the schema.
	 *
	 *	@return	The SecForm Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbSecFormTable getTableSecForm();

	/**
	 *	Get the SecGroup Table interface for the schema.
	 *
	 *	@return	The SecGroup Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbSecGroupTable getTableSecGroup();

	/**
	 *	Get the SecGroupForm Table interface for the schema.
	 *
	 *	@return	The SecGroupForm Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbSecGroupFormTable getTableSecGroupForm();

	/**
	 *	Get the SecGrpInc Table interface for the schema.
	 *
	 *	@return	The SecGrpInc Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbSecGrpIncTable getTableSecGrpInc();

	/**
	 *	Get the SecGrpMemb Table interface for the schema.
	 *
	 *	@return	The SecGrpMemb Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbSecGrpMembTable getTableSecGrpMemb();

	/**
	 *	Get the SecSession Table interface for the schema.
	 *
	 *	@return	The SecSession Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbSecSessionTable getTableSecSession();

	/**
	 *	Get the SecUser Table interface for the schema.
	 *
	 *	@return	The SecUser Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbSecUserTable getTableSecUser();

	/**
	 *	Get the SysCluster Table interface for the schema.
	 *
	 *	@return	The SysCluster Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbSysClusterTable getTableSysCluster();

	/**
	 *	Get the TSecGroup Table interface for the schema.
	 *
	 *	@return	The TSecGroup Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbTSecGroupTable getTableTSecGroup();

	/**
	 *	Get the TSecGrpInc Table interface for the schema.
	 *
	 *	@return	The TSecGrpInc Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbTSecGrpIncTable getTableTSecGrpInc();

	/**
	 *	Get the TSecGrpMemb Table interface for the schema.
	 *
	 *	@return	The TSecGrpMemb Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbTSecGrpMembTable getTableTSecGrpMemb();

	/**
	 *	Get the Tenant Table interface for the schema.
	 *
	 *	@return	The Tenant Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbTenantTable getTableTenant();

	/**
	 *	Get the Tool Table interface for the schema.
	 *
	 *	@return	The Tool Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbToolTable getTableTool();

	/**
	 *	Get the ToolSet Table interface for the schema.
	 *
	 *	@return	The ToolSet Table interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public IGiKbToolSetTable getTableToolSet();

	/**
	 *	Get the Table Permissions interface for the schema.
	 *
	 *	@return	The Table Permissions interface for the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	//public static IGiKbTablePerms getTablePerms();

	/**
	 *	Get the Table Permissions interface cast to this schema's implementation.
	 *
	 *	@return The Table Permissions interface for this schema.
	 */
	//public static IGiKbTablePerms getGiKbTablePerms();

	/**
	 *	Set the Table Permissions interface for the schema.  All fractal subclasses of
	 *	the IGiKbTablePerms implement at least that interface plus their own
	 *	accessors.
	 *
	 *	@param	value	The Table Permissions interface to be used by the schema.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	//public static void setTablePerms( IGiKbTablePerms value );

	public void bootstrapSchema(GiKbPubTableData tableData[]);
	public void bootstrapAllTablesSecurity(CFDbKeyHash256 clusterId, CFDbKeyHash256 tenantId, GiKbPubTableData tableData[]);
}
