
// Description: Java 25 DbIO implementation for GelBuiltin.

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

package server.markhome.giai.v1_1.gikb.gikb.jpa;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;
import server.markhome.giai.v1_1.gikb.gikb.jpa.GiKbJpaHooksSchema;

/*
 *	GiKbJpaGelBuiltinTable database implementation for GelBuiltin
 */
public class GiKbJpaGelBuiltinTable implements IGiKbGelBuiltinTable
{
	protected GiKbJpaSchema schema;


	public GiKbJpaGelBuiltinTable(IGiKbSchema schema) {
		if( schema == null ) {
			throw new CFNullArgumentException(getClass(), "constructor", 1, "schema" );
		}
		if (schema instanceof GiKbJpaSchema) {
			this.schema = (GiKbJpaSchema)schema;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "constructor", "schema", schema, "GiKbJpaSchema");
		}
	}

	protected boolean canCreateGelBuiltin(String S_ProcName, IGiKbAuthorization Authorization) {
		if (Authorization == null) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "Authorization");
		}
		boolean permissionGranted = false;
		CFDbKeyHash256 authUserId = Authorization.getSecUserId();
		if ((!permissionGranted) && (authUserId == null || authUserId.isNull())) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "Authorization.getSecUserId()");
		}
		// Check for "system" user
		CFDbKeyHash256 systemId = IGiKbSchema.getSystemId();
		if ((!permissionGranted) && (systemId != null && !systemId.isNull() && systemId.equals(authUserId))) {
			permissionGranted = true;
		}
		else if ((!permissionGranted) && (systemId == null || systemId.isNull())) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "IGiKbSchema.getSystemId()");
		}
		if(!permissionGranted) {
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "creategelbuiltin");
		}
		return( permissionGranted );
	}

	protected boolean canReadGelBuiltin(String S_ProcName, IGiKbAuthorization Authorization) {
		if (Authorization == null) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "Authorization");
		}
		boolean permissionGranted = false;
		CFDbKeyHash256 authUserId = Authorization.getSecUserId();
		if ((!permissionGranted) && (authUserId == null || authUserId.isNull())) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "Authorization.getSecUserId()");
		}
		// Check for "system" user
		CFDbKeyHash256 systemId = IGiKbSchema.getSystemId();
		if ((!permissionGranted) && (systemId != null && !systemId.isNull() && systemId.equals(authUserId))) {
			permissionGranted = true;
		}
		else if ((!permissionGranted) && (systemId == null || systemId.isNull())) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "IGiKbSchema.getSystemId()");
		}
		if(!permissionGranted) {
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "readgelbuiltin");
		}
		return( permissionGranted );
	}

	protected boolean canUpdateGelBuiltin(String S_ProcName, IGiKbAuthorization Authorization) {
		if (Authorization == null) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "Authorization");
		}
		boolean permissionGranted = false;
		CFDbKeyHash256 authUserId = Authorization.getSecUserId();
		if ((!permissionGranted) && (authUserId == null || authUserId.isNull())) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "Authorization.getSecUserId()");
		}
		// Check for "system" user
		CFDbKeyHash256 systemId = IGiKbSchema.getSystemId();
		if ((!permissionGranted) && (systemId != null && !systemId.isNull() && systemId.equals(authUserId))) {
			permissionGranted = true;
		}
		else if ((!permissionGranted) && (systemId == null || systemId.isNull())) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "IGiKbSchema.getSystemId()");
		}
		if(!permissionGranted) {
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "updategelbuiltin");
		}
		return( permissionGranted );
	}

	protected boolean canDeleteGelBuiltin(String S_ProcName, IGiKbAuthorization Authorization) {
		if (Authorization == null) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "Authorization");
		}
		boolean permissionGranted = false;
		CFDbKeyHash256 authUserId = Authorization.getSecUserId();
		if ((!permissionGranted) && (authUserId == null || authUserId.isNull())) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "Authorization.getSecUserId()");
		}
		// Check for "system" user
		CFDbKeyHash256 systemId = IGiKbSchema.getSystemId();
		if ((!permissionGranted) && (systemId != null && !systemId.isNull() && systemId.equals(authUserId))) {
			permissionGranted = true;
		}
		else if ((!permissionGranted) && (systemId == null || systemId.isNull())) {
			throw new CFNullArgumentException(getClass(), S_ProcName, 0, "IGiKbSchema.getSystemId()");
		}
		if(!permissionGranted) {
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "deletegelbuiltin");
		}
		return( permissionGranted );
	}

	/**
	 *	Create the instance in the database, and update the specified record
	 *	with the assigned primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be created.
	 */
	@Override
	public IGiKbGelBuiltin createGelBuiltin( IGiKbAuthorization Authorization,
		IGiKbGelBuiltin rec )
	{
		final String S_ProcName = "createGelBuiltin";
		boolean permissionGranted = canCreateGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "creategelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "createGelBuiltin", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGelBuiltin) {
			GiKbJpaGelBuiltin jparec = (GiKbJpaGelBuiltin)rec;
			GiKbJpaGelBuiltin retval = schema.getJpaHooksSchema().getGelBuiltinService().create(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "createGelBuiltin", "rec", rec, "GiKbJpaGelBuiltin");
		}
	}

	/**
	 *	Update the instance in the database, and update the specified record
	 *	with any calculated changes imposed by the associated stored procedure.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be updated
	 */
	@Override
	public IGiKbGelBuiltin updateGelBuiltin( IGiKbAuthorization Authorization,
		IGiKbGelBuiltin rec )
	{
		final String S_ProcName = "updateGelBuiltin";
		boolean permissionGranted = canUpdateGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "updateGelBuiltin", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGelBuiltin) {
			GiKbJpaGelBuiltin jparec = (GiKbJpaGelBuiltin)rec;
			GiKbJpaGelBuiltin retval = schema.getJpaHooksSchema().getGelBuiltinService().update(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "updateGelBuiltin", "rec", rec, "GiKbJpaGelBuiltin");
		}
	}

	/**
	 *	Delete the instance from the database.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	rec	The instance interface to be deleted.
	 */
	@Override
	public void deleteGelBuiltin( IGiKbAuthorization Authorization,
		IGiKbGelBuiltin rec )
	{
		final String S_ProcName = "deleteGelBuiltin";
		boolean permissionGranted = canDeleteGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			return;
		}
		if (rec instanceof GiKbJpaGelBuiltin) {
			GiKbJpaGelBuiltin jparec = (GiKbJpaGelBuiltin)rec;
			schema.getJpaHooksSchema().getGelBuiltinService().deleteByPIdx(jparec.getPKey());
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "deleteGelBuiltin", "rec", rec, "GiKbJpaGelBuiltin");
		}

		throw new CFNotImplementedYetException(getClass(), "deleteGelBuiltin");
	}

	/**
	 *	Delete the GelBuiltin instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBuiltin key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelBuiltinByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "deleteGelBuiltinByPIdx";
		boolean permissionGranted = canDeleteGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBuiltinService().deleteByPIdx(argTenantId,
		argGelCacheId,
		argGelInstId);
	}

	/**
	 *	Delete the GelBuiltin instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	@Override
	public void deleteGelBuiltinByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey argKey )
	{
		final String S_ProcName = "deleteGelBuiltinByPIdx";
		boolean permissionGranted = canDeleteGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBuiltinService().deleteByPIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredGelCacheId(),
			argKey.getRequiredGelInstId());
	}

	/**
	 *	Delete the GelBuiltin instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelBuiltinByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "deleteGelBuiltinByTenantIdx";
		boolean permissionGranted = canDeleteGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBuiltinService().deleteByTenantIdx(argTenantId);
	}


	/**
	 *	Delete the GelBuiltin instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelBuiltinByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGelBuiltinByTenantIdx";
		boolean permissionGranted = canDeleteGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBuiltinService().deleteByTenantIdx(argKey.getRequiredTenantId());
	}

	/**
	 *	Delete the GelBuiltin instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelBuiltinByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "deleteGelBuiltinByGelCacheIdx";
		boolean permissionGranted = canDeleteGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBuiltinService().deleteByGelCacheIdx(argTenantId,
		argGelCacheId);
	}


	/**
	 *	Delete the GelBuiltin instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelBuiltinByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		final String S_ProcName = "deleteGelBuiltinByGelCacheIdx";
		boolean permissionGranted = canDeleteGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBuiltinService().deleteByGelCacheIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredGelCacheId());
	}

	/**
	 *	Delete the GelBuiltin instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBuiltin key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelBuiltinByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "deleteGelBuiltinByChainIdx";
		boolean permissionGranted = canDeleteGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBuiltinService().deleteByChainIdx(argChainInstTenantId,
		argChainInstGelCacheId,
		argChainInstGelInstId);
	}


	/**
	 *	Delete the GelBuiltin instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelBuiltinByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		final String S_ProcName = "deleteGelBuiltinByChainIdx";
		boolean permissionGranted = canDeleteGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBuiltinService().deleteByChainIdx(argKey.getOptionalChainInstTenantId(),
			argKey.getOptionalChainInstGelCacheId(),
			argKey.getOptionalChainInstGelInstId());
	}


	/**
	 *	Read the derived GelBuiltin record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBuiltin instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelBuiltin readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelBuiltin retval = schema.getJpaHooksSchema().getGelBuiltinService().find(PKey);
		return(retval);
	}

	/**
	 *	Read the derived GelBuiltin record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelBuiltin readDerived( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelBuiltin retval = schema.getJpaHooksSchema().getGelBuiltinService().find(argTenantId,
		argGelCacheId,
		argGelInstId);
		return(retval);
	}

	/**
	 *	Lock the derived GelBuiltin record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBuiltin instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelBuiltin lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockDerived";
		boolean permissionGranted = canUpdateGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelBuiltin retval = schema.getJpaHooksSchema().getGelBuiltinService().lockByPIdx(PKey);
		return(retval);
	}

	/**
	 *	Read all GelBuiltin instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelBuiltin[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllDerived";
		boolean permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		List<GiKbJpaGelBuiltin> retlist = schema.getJpaHooksSchema().getGelBuiltinService().findAll();
		IGiKbGelBuiltin[] retset = new IGiKbGelBuiltin[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelBuiltin cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived GelBuiltin record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelBuiltin readDerivedByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readDerivedByPIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbGelBuiltin retval = schema.getJpaHooksSchema().getGelBuiltinService().find(argTenantId,
		argGelCacheId,
		argGelInstId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readgelbuiltin")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived GelBuiltin record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelBuiltin[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readDerivedByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelBuiltin> retlist = schema.getJpaHooksSchema().getGelBuiltinService().findByTenantIdx(argTenantId);
		IGiKbGelBuiltin[] retset = new IGiKbGelBuiltin[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelBuiltin cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GelBuiltin record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelBuiltin[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "readDerivedByGelCacheIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelBuiltin> retlist = schema.getJpaHooksSchema().getGelBuiltinService().findByGelCacheIdx(argTenantId,
		argGelCacheId);
		IGiKbGelBuiltin[] retset = new IGiKbGelBuiltin[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelBuiltin cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GelBuiltin record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelBuiltin[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "readDerivedByChainIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelBuiltin> retlist = schema.getJpaHooksSchema().getGelBuiltinService().findByChainIdx(argChainInstTenantId,
		argChainInstGelCacheId,
		argChainInstGelInstId);
		IGiKbGelBuiltin[] retset = new IGiKbGelBuiltin[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelBuiltin cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the specific GelBuiltin record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBuiltin instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBuiltin readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec");
	}

	/**
	 *	Read the specific GelBuiltin record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBuiltin instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBuiltin readRec( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec-args");
	}

	/**
	 *	Lock the specific GelBuiltin record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBuiltin instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBuiltin lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		boolean permissionGranted = canUpdateGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "lockRec");
	}

	/**
	 *	Read all the specific GelBuiltin record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelBuiltin instances in the database accessible for the Authorization.
	 */
	@Override
	public IGiKbGelBuiltin[] readAllRec( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllRec";
		boolean permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readAllRec");
	}


	/**
	 *	Read the specific GelBuiltin record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBuiltin readRecByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readRecByPIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByPIdx");
	}

	/**
	 *	Read an array of the specific GelBuiltin record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBuiltin[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readRecByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByTenantIdx");
	}

	/**
	 *	Read an array of the specific GelBuiltin record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBuiltin[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "readRecByGelCacheIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGelCacheIdx");
	}

	/**
	 *	Read an array of the specific GelBuiltin record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBuiltin key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBuiltin[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "readRecByChainIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBuiltin(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelbuiltin", IGiKbSchema.SCHEMA_NAME, IGiKbGelBuiltinTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByChainIdx");
	}
}
