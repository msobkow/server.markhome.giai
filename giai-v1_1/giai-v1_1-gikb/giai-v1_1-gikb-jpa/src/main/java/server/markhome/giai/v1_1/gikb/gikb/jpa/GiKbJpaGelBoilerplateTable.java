
// Description: Java 25 DbIO implementation for GelBoilerplate.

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
 *	GiKbJpaGelBoilerplateTable database implementation for GelBoilerplate
 */
public class GiKbJpaGelBoilerplateTable implements IGiKbGelBoilerplateTable
{
	protected GiKbJpaSchema schema;


	public GiKbJpaGelBoilerplateTable(IGiKbSchema schema) {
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

	protected boolean canCreateGelBoilerplate(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "creategelboilerplate");
		}
		return( permissionGranted );
	}

	protected boolean canReadGelBoilerplate(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "readgelboilerplate");
		}
		return( permissionGranted );
	}

	protected boolean canUpdateGelBoilerplate(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "updategelboilerplate");
		}
		return( permissionGranted );
	}

	protected boolean canDeleteGelBoilerplate(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "deletegelboilerplate");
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
	public IGiKbGelBoilerplate createGelBoilerplate( IGiKbAuthorization Authorization,
		IGiKbGelBoilerplate rec )
	{
		final String S_ProcName = "createGelBoilerplate";
		boolean permissionGranted = canCreateGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "creategelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "createGelBoilerplate", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGelBoilerplate) {
			GiKbJpaGelBoilerplate jparec = (GiKbJpaGelBoilerplate)rec;
			GiKbJpaGelBoilerplate retval = schema.getJpaHooksSchema().getGelBoilerplateService().create(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "createGelBoilerplate", "rec", rec, "GiKbJpaGelBoilerplate");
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
	public IGiKbGelBoilerplate updateGelBoilerplate( IGiKbAuthorization Authorization,
		IGiKbGelBoilerplate rec )
	{
		final String S_ProcName = "updateGelBoilerplate";
		boolean permissionGranted = canUpdateGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "updateGelBoilerplate", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGelBoilerplate) {
			GiKbJpaGelBoilerplate jparec = (GiKbJpaGelBoilerplate)rec;
			GiKbJpaGelBoilerplate retval = schema.getJpaHooksSchema().getGelBoilerplateService().update(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "updateGelBoilerplate", "rec", rec, "GiKbJpaGelBoilerplate");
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
	public void deleteGelBoilerplate( IGiKbAuthorization Authorization,
		IGiKbGelBoilerplate rec )
	{
		final String S_ProcName = "deleteGelBoilerplate";
		boolean permissionGranted = canDeleteGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			return;
		}
		if (rec instanceof GiKbJpaGelBoilerplate) {
			GiKbJpaGelBoilerplate jparec = (GiKbJpaGelBoilerplate)rec;
			schema.getJpaHooksSchema().getGelBoilerplateService().deleteByPIdx(jparec.getPKey());
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "deleteGelBoilerplate", "rec", rec, "GiKbJpaGelBoilerplate");
		}

		throw new CFNotImplementedYetException(getClass(), "deleteGelBoilerplate");
	}

	/**
	 *	Delete the GelBoilerplate instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBoilerplate key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelBoilerplateByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "deleteGelBoilerplateByPIdx";
		boolean permissionGranted = canDeleteGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBoilerplateService().deleteByPIdx(argTenantId,
		argGelCacheId,
		argGelInstId);
	}

	/**
	 *	Delete the GelBoilerplate instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	@Override
	public void deleteGelBoilerplateByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey argKey )
	{
		final String S_ProcName = "deleteGelBoilerplateByPIdx";
		boolean permissionGranted = canDeleteGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBoilerplateService().deleteByPIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredGelCacheId(),
			argKey.getRequiredGelInstId());
	}

	/**
	 *	Delete the GelBoilerplate instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBoilerplate key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelBoilerplateByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "deleteGelBoilerplateByTenantIdx";
		boolean permissionGranted = canDeleteGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBoilerplateService().deleteByTenantIdx(argTenantId);
	}


	/**
	 *	Delete the GelBoilerplate instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelBoilerplateByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGelBoilerplateByTenantIdx";
		boolean permissionGranted = canDeleteGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBoilerplateService().deleteByTenantIdx(argKey.getRequiredTenantId());
	}

	/**
	 *	Delete the GelBoilerplate instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBoilerplate key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelBoilerplateByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "deleteGelBoilerplateByGelCacheIdx";
		boolean permissionGranted = canDeleteGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBoilerplateService().deleteByGelCacheIdx(argTenantId,
		argGelCacheId);
	}


	/**
	 *	Delete the GelBoilerplate instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelBoilerplateByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		final String S_ProcName = "deleteGelBoilerplateByGelCacheIdx";
		boolean permissionGranted = canDeleteGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBoilerplateService().deleteByGelCacheIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredGelCacheId());
	}

	/**
	 *	Delete the GelBoilerplate instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBoilerplate key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelBoilerplateByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "deleteGelBoilerplateByChainIdx";
		boolean permissionGranted = canDeleteGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBoilerplateService().deleteByChainIdx(argChainInstTenantId,
		argChainInstGelCacheId,
		argChainInstGelInstId);
	}


	/**
	 *	Delete the GelBoilerplate instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelBoilerplateByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		final String S_ProcName = "deleteGelBoilerplateByChainIdx";
		boolean permissionGranted = canDeleteGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelBoilerplateService().deleteByChainIdx(argKey.getOptionalChainInstTenantId(),
			argKey.getOptionalChainInstGelCacheId(),
			argKey.getOptionalChainInstGelInstId());
	}


	/**
	 *	Read the derived GelBoilerplate record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBoilerplate instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelBoilerplate readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelBoilerplate retval = schema.getJpaHooksSchema().getGelBoilerplateService().find(PKey);
		return(retval);
	}

	/**
	 *	Read the derived GelBoilerplate record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelBoilerplate readDerived( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelBoilerplate retval = schema.getJpaHooksSchema().getGelBoilerplateService().find(argTenantId,
		argGelCacheId,
		argGelInstId);
		return(retval);
	}

	/**
	 *	Lock the derived GelBoilerplate record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBoilerplate instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelBoilerplate lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockDerived";
		boolean permissionGranted = canUpdateGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelBoilerplate retval = schema.getJpaHooksSchema().getGelBoilerplateService().lockByPIdx(PKey);
		return(retval);
	}

	/**
	 *	Read all GelBoilerplate instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelBoilerplate[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllDerived";
		boolean permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		List<GiKbJpaGelBoilerplate> retlist = schema.getJpaHooksSchema().getGelBoilerplateService().findAll();
		IGiKbGelBoilerplate[] retset = new IGiKbGelBoilerplate[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelBoilerplate cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived GelBoilerplate record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelBoilerplate readDerivedByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readDerivedByPIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbGelBoilerplate retval = schema.getJpaHooksSchema().getGelBoilerplateService().find(argTenantId,
		argGelCacheId,
		argGelInstId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readgelboilerplate")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived GelBoilerplate record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelBoilerplate[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readDerivedByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelBoilerplate> retlist = schema.getJpaHooksSchema().getGelBoilerplateService().findByTenantIdx(argTenantId);
		IGiKbGelBoilerplate[] retset = new IGiKbGelBoilerplate[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelBoilerplate cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GelBoilerplate record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelBoilerplate[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "readDerivedByGelCacheIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelBoilerplate> retlist = schema.getJpaHooksSchema().getGelBoilerplateService().findByGelCacheIdx(argTenantId,
		argGelCacheId);
		IGiKbGelBoilerplate[] retset = new IGiKbGelBoilerplate[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelBoilerplate cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GelBoilerplate record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelBoilerplate[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "readDerivedByChainIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelBoilerplate> retlist = schema.getJpaHooksSchema().getGelBoilerplateService().findByChainIdx(argChainInstTenantId,
		argChainInstGelCacheId,
		argChainInstGelInstId);
		IGiKbGelBoilerplate[] retset = new IGiKbGelBoilerplate[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelBoilerplate cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the specific GelBoilerplate record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBoilerplate instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBoilerplate readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec");
	}

	/**
	 *	Read the specific GelBoilerplate record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBoilerplate instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBoilerplate readRec( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec-args");
	}

	/**
	 *	Lock the specific GelBoilerplate record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelBoilerplate instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBoilerplate lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		boolean permissionGranted = canUpdateGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "lockRec");
	}

	/**
	 *	Read all the specific GelBoilerplate record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelBoilerplate instances in the database accessible for the Authorization.
	 */
	@Override
	public IGiKbGelBoilerplate[] readAllRec( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllRec";
		boolean permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readAllRec");
	}


	/**
	 *	Read the specific GelBoilerplate record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBoilerplate readRecByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readRecByPIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByPIdx");
	}

	/**
	 *	Read an array of the specific GelBoilerplate record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBoilerplate[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readRecByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByTenantIdx");
	}

	/**
	 *	Read an array of the specific GelBoilerplate record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBoilerplate[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "readRecByGelCacheIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGelCacheIdx");
	}

	/**
	 *	Read an array of the specific GelBoilerplate record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelBoilerplate key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelBoilerplate[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "readRecByChainIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelBoilerplate(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelboilerplate", IGiKbSchema.SCHEMA_NAME, IGiKbGelBoilerplateTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByChainIdx");
	}
}
