
// Description: Java 25 DbIO implementation for GenIterator.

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
 *	GiKbJpaGenIteratorTable database implementation for GenIterator
 */
public class GiKbJpaGenIteratorTable implements IGiKbGenIteratorTable
{
	protected GiKbJpaSchema schema;


	public GiKbJpaGenIteratorTable(IGiKbSchema schema) {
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

	protected boolean canCreateGenIterator(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "creategeniterator");
		}
		return( permissionGranted );
	}

	protected boolean canReadGenIterator(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "readgeniterator");
		}
		return( permissionGranted );
	}

	protected boolean canUpdateGenIterator(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "updategeniterator");
		}
		return( permissionGranted );
	}

	protected boolean canDeleteGenIterator(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "deletegeniterator");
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
	public IGiKbGenIterator createGenIterator( IGiKbAuthorization Authorization,
		IGiKbGenIterator rec )
	{
		final String S_ProcName = "createGenIterator";
		boolean permissionGranted = canCreateGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "creategeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "createGenIterator", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGenIterator) {
			GiKbJpaGenIterator jparec = (GiKbJpaGenIterator)rec;
			GiKbJpaGenIterator retval = schema.getJpaHooksSchema().getGenIteratorService().create(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "createGenIterator", "rec", rec, "GiKbJpaGenIterator");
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
	public IGiKbGenIterator updateGenIterator( IGiKbAuthorization Authorization,
		IGiKbGenIterator rec )
	{
		final String S_ProcName = "updateGenIterator";
		boolean permissionGranted = canUpdateGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "updateGenIterator", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGenIterator) {
			GiKbJpaGenIterator jparec = (GiKbJpaGenIterator)rec;
			GiKbJpaGenIterator retval = schema.getJpaHooksSchema().getGenIteratorService().update(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "updateGenIterator", "rec", rec, "GiKbJpaGenIterator");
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
	public void deleteGenIterator( IGiKbAuthorization Authorization,
		IGiKbGenIterator rec )
	{
		final String S_ProcName = "deleteGenIterator";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			return;
		}
		if (rec instanceof GiKbJpaGenIterator) {
			GiKbJpaGenIterator jparec = (GiKbJpaGenIterator)rec;
			schema.getJpaHooksSchema().getGenIteratorService().deleteByItemIdIdx(jparec.getPKey());
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "deleteGenIterator", "rec", rec, "GiKbJpaGenIterator");
		}

		throw new CFNotImplementedYetException(getClass(), "deleteGenIterator");
	}

	/**
	 *	Delete the GenIterator instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenIterator key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenIteratorByItemIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "deleteGenIteratorByItemIdIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByItemIdIdx(argTenantId,
		argCartridgeId,
		argItemId);
	}

	/**
	 *	Delete the GenIterator instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	@Override
	public void deleteGenIteratorByItemIdIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey argKey )
	{
		final String S_ProcName = "deleteGenIteratorByItemIdIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByItemIdIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredCartridgeId(),
			argKey.getRequiredItemId());
	}

	/**
	 *	Delete the GenIterator instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenIterator key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenIteratorByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "deleteGenIteratorByTenantIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByTenantIdx(argTenantId);
	}


	/**
	 *	Delete the GenIterator instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenIteratorByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGenIteratorByTenantIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByTenantIdx(argKey.getRequiredTenantId());
	}

	/**
	 *	Delete the GenIterator instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenIterator key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenIteratorByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		final String S_ProcName = "deleteGenIteratorByCartIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByCartIdx(argTenantId,
		argCartridgeId);
	}


	/**
	 *	Delete the GenIterator instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenIteratorByCartIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByCartIdxKey argKey )
	{
		final String S_ProcName = "deleteGenIteratorByCartIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByCartIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredCartridgeId());
	}

	/**
	 *	Delete the GenIterator instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenIterator key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenIteratorByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		final String S_ProcName = "deleteGenIteratorByRuleTypeIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByRuleTypeIdx(argRuleTypeId);
	}


	/**
	 *	Delete the GenIterator instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenIteratorByRuleTypeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByRuleTypeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenIteratorByRuleTypeIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByRuleTypeIdx(argKey.getRequiredRuleTypeId());
	}

	/**
	 *	Delete the GenIterator instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenIterator key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenIteratorByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		final String S_ProcName = "deleteGenIteratorByToolSetIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByToolSetIdx(argToolSetId);
	}


	/**
	 *	Delete the GenIterator instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenIteratorByToolSetIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByToolSetIdxKey argKey )
	{
		final String S_ProcName = "deleteGenIteratorByToolSetIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByToolSetIdx(argKey.getRequiredToolSetId());
	}

	/**
	 *	Delete the GenIterator instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenIterator key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenIteratorByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		final String S_ProcName = "deleteGenIteratorByScopeIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByScopeIdx(argScopeDefId);
	}


	/**
	 *	Delete the GenIterator instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenIteratorByScopeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByScopeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenIteratorByScopeIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByScopeIdx(argKey.getOptionalScopeDefId());
	}

	/**
	 *	Delete the GenIterator instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenIterator key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenIteratorByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		final String S_ProcName = "deleteGenIteratorByGenDefIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByGenDefIdx(argGenDefId);
	}


	/**
	 *	Delete the GenIterator instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenIteratorByGenDefIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGenDefIdxKey argKey )
	{
		final String S_ProcName = "deleteGenIteratorByGenDefIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByGenDefIdx(argKey.getRequiredGenDefId());
	}

	/**
	 *	Delete the GenIterator instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenIterator key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenIteratorByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		final String S_ProcName = "deleteGenIteratorByAltIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByAltIdx(argName,
		argToolSetId,
		argScopeDefId,
		argGenDefId);
	}


	/**
	 *	Delete the GenIterator instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenIteratorByAltIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByAltIdxKey argKey )
	{
		final String S_ProcName = "deleteGenIteratorByAltIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByAltIdx(argKey.getRequiredName(),
			argKey.getRequiredToolSetId(),
			argKey.getOptionalScopeDefId(),
			argKey.getRequiredGenDefId());
	}

	/**
	 *	Delete the GenIterator instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenIterator key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenIteratorByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		final String S_ProcName = "deleteGenIteratorByGelExecIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByGelExecIdx(argGelExecutableTenantId,
		argGelExecutableGelCacheId,
		argGelExecutableId);
	}


	/**
	 *	Delete the GenIterator instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenIteratorByGelExecIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGelExecIdxKey argKey )
	{
		final String S_ProcName = "deleteGenIteratorByGelExecIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByGelExecIdx(argKey.getOptionalGelExecutableTenantId(),
			argKey.getOptionalGelExecutableGelCacheId(),
			argKey.getOptionalGelExecutableId());
	}

	/**
	 *	Delete the GenIterator instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenIterator key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenIteratorByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		final String S_ProcName = "deleteGenIteratorByProbeIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByProbeIdx(argProbeTenantId,
		argProbeCartridgeId,
		argProbeGenItemId);
	}


	/**
	 *	Delete the GenIterator instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenIteratorByProbeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByProbeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenIteratorByProbeIdx";
		boolean permissionGranted = canDeleteGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenIteratorService().deleteByProbeIdx(argKey.getOptionalProbeTenantId(),
			argKey.getOptionalProbeCartridgeId(),
			argKey.getOptionalProbeGenItemId());
	}


	/**
	 *	Read the derived GenIterator record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenIterator instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenIterator readDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGenIterator retval = schema.getJpaHooksSchema().getGenIteratorService().find(PKey);
		return(retval);
	}

	/**
	 *	Read the derived GenIterator record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenIterator readDerived( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGenIterator retval = schema.getJpaHooksSchema().getGenIteratorService().find(argTenantId,
		argCartridgeId,
		argItemId);
		return(retval);
	}

	/**
	 *	Lock the derived GenIterator record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenIterator lockDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockDerived";
		boolean permissionGranted = canUpdateGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGenIterator retval = schema.getJpaHooksSchema().getGenIteratorService().lockByItemIdIdx(PKey);
		return(retval);
	}

	/**
	 *	Read all GenIterator instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenIterator[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllDerived";
		boolean permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		List<GiKbJpaGenIterator> retlist = schema.getJpaHooksSchema().getGenIteratorService().findAll();
		IGiKbGenIterator[] retset = new IGiKbGenIterator[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenIterator cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived GenIterator record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenIterator readDerivedByItemIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readDerivedByItemIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbGenIterator retval = schema.getJpaHooksSchema().getGenIteratorService().find(argTenantId,
		argCartridgeId,
		argItemId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readgeniterator")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived GenIterator record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenIterator[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readDerivedByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenIterator> retlist = schema.getJpaHooksSchema().getGenIteratorService().findByTenantIdx(argTenantId);
		IGiKbGenIterator[] retset = new IGiKbGenIterator[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenIterator cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenIterator record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenIterator[] readDerivedByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		final String S_ProcName = "readDerivedByCartIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenIterator> retlist = schema.getJpaHooksSchema().getGenIteratorService().findByCartIdx(argTenantId,
		argCartridgeId);
		IGiKbGenIterator[] retset = new IGiKbGenIterator[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenIterator cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenIterator record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenIterator[] readDerivedByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		final String S_ProcName = "readDerivedByRuleTypeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenIterator> retlist = schema.getJpaHooksSchema().getGenIteratorService().findByRuleTypeIdx(argRuleTypeId);
		IGiKbGenIterator[] retset = new IGiKbGenIterator[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenIterator cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenIterator record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenIterator[] readDerivedByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		final String S_ProcName = "readDerivedByToolSetIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenIterator> retlist = schema.getJpaHooksSchema().getGenIteratorService().findByToolSetIdx(argToolSetId);
		IGiKbGenIterator[] retset = new IGiKbGenIterator[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenIterator cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenIterator record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenIterator[] readDerivedByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		final String S_ProcName = "readDerivedByScopeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenIterator> retlist = schema.getJpaHooksSchema().getGenIteratorService().findByScopeIdx(argScopeDefId);
		IGiKbGenIterator[] retset = new IGiKbGenIterator[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenIterator cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenIterator record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenIterator[] readDerivedByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		final String S_ProcName = "readDerivedByGenDefIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenIterator> retlist = schema.getJpaHooksSchema().getGenIteratorService().findByGenDefIdx(argGenDefId);
		IGiKbGenIterator[] retset = new IGiKbGenIterator[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenIterator cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived GenIterator record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenIterator readDerivedByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		final String S_ProcName = "readDerivedByAltIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbGenIterator retval = schema.getJpaHooksSchema().getGenIteratorService().findByAltIdx(argName,
		argToolSetId,
		argScopeDefId,
		argGenDefId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readgeniterator")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived GenIterator record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenIterator[] readDerivedByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		final String S_ProcName = "readDerivedByGelExecIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenIterator> retlist = schema.getJpaHooksSchema().getGenIteratorService().findByGelExecIdx(argGelExecutableTenantId,
		argGelExecutableGelCacheId,
		argGelExecutableId);
		IGiKbGenIterator[] retset = new IGiKbGenIterator[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenIterator cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenIterator record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenIterator[] readDerivedByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		final String S_ProcName = "readDerivedByProbeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenIterator> retlist = schema.getJpaHooksSchema().getGenIteratorService().findByProbeIdx(argProbeTenantId,
		argProbeCartridgeId,
		argProbeGenItemId);
		IGiKbGenIterator[] retset = new IGiKbGenIterator[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenIterator cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the specific GenIterator record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator readRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec");
	}

	/**
	 *	Read the specific GenIterator record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator readRec( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec-args");
	}

	/**
	 *	Lock the specific GenIterator record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenIterator instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator lockRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockRec";
		boolean permissionGranted = canUpdateGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "lockRec");
	}

	/**
	 *	Read all the specific GenIterator record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GenIterator instances in the database accessible for the Authorization.
	 */
	@Override
	public IGiKbGenIterator[] readAllRec( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllRec";
		boolean permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readAllRec");
	}


	/**
	 *	Read the specific GenIterator record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator readRecByItemIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readRecByItemIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByItemIdIdx");
	}

	/**
	 *	Read an array of the specific GenIterator record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readRecByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByTenantIdx");
	}

	/**
	 *	Read an array of the specific GenIterator record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator[] readRecByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		final String S_ProcName = "readRecByCartIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByCartIdx");
	}

	/**
	 *	Read an array of the specific GenIterator record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator[] readRecByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		final String S_ProcName = "readRecByRuleTypeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByRuleTypeIdx");
	}

	/**
	 *	Read an array of the specific GenIterator record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator[] readRecByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		final String S_ProcName = "readRecByToolSetIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByToolSetIdx");
	}

	/**
	 *	Read an array of the specific GenIterator record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator[] readRecByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		final String S_ProcName = "readRecByScopeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByScopeIdx");
	}

	/**
	 *	Read an array of the specific GenIterator record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator[] readRecByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		final String S_ProcName = "readRecByGenDefIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGenDefIdx");
	}

	/**
	 *	Read the specific GenIterator record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator readRecByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		final String S_ProcName = "readRecByAltIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByAltIdx");
	}

	/**
	 *	Read an array of the specific GenIterator record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator[] readRecByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		final String S_ProcName = "readRecByGelExecIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGelExecIdx");
	}

	/**
	 *	Read an array of the specific GenIterator record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenIterator key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenIterator[] readRecByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		final String S_ProcName = "readRecByProbeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenIterator(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgeniterator", IGiKbSchema.SCHEMA_NAME, IGiKbGenIteratorTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByProbeIdx");
	}
}
