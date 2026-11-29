
// Description: Java 25 DbIO implementation for GenReference.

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
 *	GiKbJpaGenReferenceTable database implementation for GenReference
 */
public class GiKbJpaGenReferenceTable implements IGiKbGenReferenceTable
{
	protected GiKbJpaSchema schema;


	public GiKbJpaGenReferenceTable(IGiKbSchema schema) {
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

	protected boolean canCreateGenReference(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "creategenreference");
		}
		return( permissionGranted );
	}

	protected boolean canReadGenReference(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "readgenreference");
		}
		return( permissionGranted );
	}

	protected boolean canUpdateGenReference(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "updategenreference");
		}
		return( permissionGranted );
	}

	protected boolean canDeleteGenReference(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "deletegenreference");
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
	public IGiKbGenReference createGenReference( IGiKbAuthorization Authorization,
		IGiKbGenReference rec )
	{
		final String S_ProcName = "createGenReference";
		boolean permissionGranted = canCreateGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "creategenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "createGenReference", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGenReference) {
			GiKbJpaGenReference jparec = (GiKbJpaGenReference)rec;
			GiKbJpaGenReference retval = schema.getJpaHooksSchema().getGenReferenceService().create(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "createGenReference", "rec", rec, "GiKbJpaGenReference");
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
	public IGiKbGenReference updateGenReference( IGiKbAuthorization Authorization,
		IGiKbGenReference rec )
	{
		final String S_ProcName = "updateGenReference";
		boolean permissionGranted = canUpdateGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "updateGenReference", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGenReference) {
			GiKbJpaGenReference jparec = (GiKbJpaGenReference)rec;
			GiKbJpaGenReference retval = schema.getJpaHooksSchema().getGenReferenceService().update(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "updateGenReference", "rec", rec, "GiKbJpaGenReference");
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
	public void deleteGenReference( IGiKbAuthorization Authorization,
		IGiKbGenReference rec )
	{
		final String S_ProcName = "deleteGenReference";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			return;
		}
		if (rec instanceof GiKbJpaGenReference) {
			GiKbJpaGenReference jparec = (GiKbJpaGenReference)rec;
			schema.getJpaHooksSchema().getGenReferenceService().deleteByItemIdIdx(jparec.getPKey());
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "deleteGenReference", "rec", rec, "GiKbJpaGenReference");
		}

		throw new CFNotImplementedYetException(getClass(), "deleteGenReference");
	}

	/**
	 *	Delete the GenReference instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenReferenceByItemIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "deleteGenReferenceByItemIdIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByItemIdIdx(argTenantId,
		argCartridgeId,
		argItemId);
	}

	/**
	 *	Delete the GenReference instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	@Override
	public void deleteGenReferenceByItemIdIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey argKey )
	{
		final String S_ProcName = "deleteGenReferenceByItemIdIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByItemIdIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredCartridgeId(),
			argKey.getRequiredItemId());
	}

	/**
	 *	Delete the GenReference instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenReferenceByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "deleteGenReferenceByTenantIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByTenantIdx(argTenantId);
	}


	/**
	 *	Delete the GenReference instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenReferenceByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGenReferenceByTenantIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByTenantIdx(argKey.getRequiredTenantId());
	}

	/**
	 *	Delete the GenReference instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenReferenceByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		final String S_ProcName = "deleteGenReferenceByCartIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByCartIdx(argTenantId,
		argCartridgeId);
	}


	/**
	 *	Delete the GenReference instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenReferenceByCartIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByCartIdxKey argKey )
	{
		final String S_ProcName = "deleteGenReferenceByCartIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByCartIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredCartridgeId());
	}

	/**
	 *	Delete the GenReference instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenReferenceByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		final String S_ProcName = "deleteGenReferenceByRuleTypeIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByRuleTypeIdx(argRuleTypeId);
	}


	/**
	 *	Delete the GenReference instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenReferenceByRuleTypeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByRuleTypeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenReferenceByRuleTypeIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByRuleTypeIdx(argKey.getRequiredRuleTypeId());
	}

	/**
	 *	Delete the GenReference instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenReferenceByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		final String S_ProcName = "deleteGenReferenceByToolSetIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByToolSetIdx(argToolSetId);
	}


	/**
	 *	Delete the GenReference instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenReferenceByToolSetIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByToolSetIdxKey argKey )
	{
		final String S_ProcName = "deleteGenReferenceByToolSetIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByToolSetIdx(argKey.getRequiredToolSetId());
	}

	/**
	 *	Delete the GenReference instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenReferenceByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		final String S_ProcName = "deleteGenReferenceByScopeIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByScopeIdx(argScopeDefId);
	}


	/**
	 *	Delete the GenReference instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenReferenceByScopeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByScopeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenReferenceByScopeIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByScopeIdx(argKey.getOptionalScopeDefId());
	}

	/**
	 *	Delete the GenReference instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenReferenceByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		final String S_ProcName = "deleteGenReferenceByGenDefIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByGenDefIdx(argGenDefId);
	}


	/**
	 *	Delete the GenReference instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenReferenceByGenDefIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGenDefIdxKey argKey )
	{
		final String S_ProcName = "deleteGenReferenceByGenDefIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByGenDefIdx(argKey.getRequiredGenDefId());
	}

	/**
	 *	Delete the GenReference instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenReferenceByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		final String S_ProcName = "deleteGenReferenceByAltIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByAltIdx(argName,
		argToolSetId,
		argScopeDefId,
		argGenDefId);
	}


	/**
	 *	Delete the GenReference instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenReferenceByAltIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByAltIdxKey argKey )
	{
		final String S_ProcName = "deleteGenReferenceByAltIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByAltIdx(argKey.getRequiredName(),
			argKey.getRequiredToolSetId(),
			argKey.getOptionalScopeDefId(),
			argKey.getRequiredGenDefId());
	}

	/**
	 *	Delete the GenReference instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenReferenceByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		final String S_ProcName = "deleteGenReferenceByGelExecIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByGelExecIdx(argGelExecutableTenantId,
		argGelExecutableGelCacheId,
		argGelExecutableId);
	}


	/**
	 *	Delete the GenReference instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenReferenceByGelExecIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGelExecIdxKey argKey )
	{
		final String S_ProcName = "deleteGenReferenceByGelExecIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByGelExecIdx(argKey.getOptionalGelExecutableTenantId(),
			argKey.getOptionalGelExecutableGelCacheId(),
			argKey.getOptionalGelExecutableId());
	}

	/**
	 *	Delete the GenReference instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenReferenceByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		final String S_ProcName = "deleteGenReferenceByProbeIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByProbeIdx(argProbeTenantId,
		argProbeCartridgeId,
		argProbeGenItemId);
	}


	/**
	 *	Delete the GenReference instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenReferenceByProbeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByProbeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenReferenceByProbeIdx";
		boolean permissionGranted = canDeleteGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenReferenceService().deleteByProbeIdx(argKey.getOptionalProbeTenantId(),
			argKey.getOptionalProbeCartridgeId(),
			argKey.getOptionalProbeGenItemId());
	}


	/**
	 *	Read the derived GenReference record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenReference instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenReference readDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGenReference retval = schema.getJpaHooksSchema().getGenReferenceService().find(PKey);
		return(retval);
	}

	/**
	 *	Read the derived GenReference record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenReference readDerived( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGenReference retval = schema.getJpaHooksSchema().getGenReferenceService().find(argTenantId,
		argCartridgeId,
		argItemId);
		return(retval);
	}

	/**
	 *	Lock the derived GenReference record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenReference instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenReference lockDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockDerived";
		boolean permissionGranted = canUpdateGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGenReference retval = schema.getJpaHooksSchema().getGenReferenceService().lockByItemIdIdx(PKey);
		return(retval);
	}

	/**
	 *	Read all GenReference instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenReference[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllDerived";
		boolean permissionGranted = canReadGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		List<GiKbJpaGenReference> retlist = schema.getJpaHooksSchema().getGenReferenceService().findAll();
		IGiKbGenReference[] retset = new IGiKbGenReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived GenReference record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenReference readDerivedByItemIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readDerivedByItemIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbGenReference retval = schema.getJpaHooksSchema().getGenReferenceService().find(argTenantId,
		argCartridgeId,
		argItemId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readgenreference")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived GenReference record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenReference[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readDerivedByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenReference> retlist = schema.getJpaHooksSchema().getGenReferenceService().findByTenantIdx(argTenantId);
		IGiKbGenReference[] retset = new IGiKbGenReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenReference record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenReference[] readDerivedByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		final String S_ProcName = "readDerivedByCartIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenReference> retlist = schema.getJpaHooksSchema().getGenReferenceService().findByCartIdx(argTenantId,
		argCartridgeId);
		IGiKbGenReference[] retset = new IGiKbGenReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenReference record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenReference[] readDerivedByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		final String S_ProcName = "readDerivedByRuleTypeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenReference> retlist = schema.getJpaHooksSchema().getGenReferenceService().findByRuleTypeIdx(argRuleTypeId);
		IGiKbGenReference[] retset = new IGiKbGenReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenReference record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenReference[] readDerivedByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		final String S_ProcName = "readDerivedByToolSetIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenReference> retlist = schema.getJpaHooksSchema().getGenReferenceService().findByToolSetIdx(argToolSetId);
		IGiKbGenReference[] retset = new IGiKbGenReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenReference record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenReference[] readDerivedByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		final String S_ProcName = "readDerivedByScopeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenReference> retlist = schema.getJpaHooksSchema().getGenReferenceService().findByScopeIdx(argScopeDefId);
		IGiKbGenReference[] retset = new IGiKbGenReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenReference record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenReference[] readDerivedByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		final String S_ProcName = "readDerivedByGenDefIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenReference> retlist = schema.getJpaHooksSchema().getGenReferenceService().findByGenDefIdx(argGenDefId);
		IGiKbGenReference[] retset = new IGiKbGenReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived GenReference record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenReference readDerivedByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		final String S_ProcName = "readDerivedByAltIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbGenReference retval = schema.getJpaHooksSchema().getGenReferenceService().findByAltIdx(argName,
		argToolSetId,
		argScopeDefId,
		argGenDefId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readgenreference")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived GenReference record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenReference[] readDerivedByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		final String S_ProcName = "readDerivedByGelExecIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenReference> retlist = schema.getJpaHooksSchema().getGenReferenceService().findByGelExecIdx(argGelExecutableTenantId,
		argGelExecutableGelCacheId,
		argGelExecutableId);
		IGiKbGenReference[] retset = new IGiKbGenReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenReference record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenReference[] readDerivedByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		final String S_ProcName = "readDerivedByProbeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenReference> retlist = schema.getJpaHooksSchema().getGenReferenceService().findByProbeIdx(argProbeTenantId,
		argProbeCartridgeId,
		argProbeGenItemId);
		IGiKbGenReference[] retset = new IGiKbGenReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the specific GenReference record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenReference instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference readRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec");
	}

	/**
	 *	Read the specific GenReference record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenReference instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference readRec( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec-args");
	}

	/**
	 *	Lock the specific GenReference record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenReference instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference lockRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockRec";
		boolean permissionGranted = canUpdateGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "lockRec");
	}

	/**
	 *	Read all the specific GenReference record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GenReference instances in the database accessible for the Authorization.
	 */
	@Override
	public IGiKbGenReference[] readAllRec( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllRec";
		boolean permissionGranted = canReadGenReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readAllRec");
	}


	/**
	 *	Read the specific GenReference record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference readRecByItemIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readRecByItemIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByItemIdIdx");
	}

	/**
	 *	Read an array of the specific GenReference record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readRecByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByTenantIdx");
	}

	/**
	 *	Read an array of the specific GenReference record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference[] readRecByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		final String S_ProcName = "readRecByCartIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByCartIdx");
	}

	/**
	 *	Read an array of the specific GenReference record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference[] readRecByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		final String S_ProcName = "readRecByRuleTypeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByRuleTypeIdx");
	}

	/**
	 *	Read an array of the specific GenReference record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference[] readRecByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		final String S_ProcName = "readRecByToolSetIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByToolSetIdx");
	}

	/**
	 *	Read an array of the specific GenReference record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference[] readRecByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		final String S_ProcName = "readRecByScopeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByScopeIdx");
	}

	/**
	 *	Read an array of the specific GenReference record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference[] readRecByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		final String S_ProcName = "readRecByGenDefIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGenDefIdx");
	}

	/**
	 *	Read the specific GenReference record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference readRecByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		final String S_ProcName = "readRecByAltIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByAltIdx");
	}

	/**
	 *	Read an array of the specific GenReference record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference[] readRecByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		final String S_ProcName = "readRecByGelExecIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGelExecIdx");
	}

	/**
	 *	Read an array of the specific GenReference record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenReference[] readRecByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		final String S_ProcName = "readRecByProbeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenreference", IGiKbSchema.SCHEMA_NAME, IGiKbGenReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByProbeIdx");
	}
}
