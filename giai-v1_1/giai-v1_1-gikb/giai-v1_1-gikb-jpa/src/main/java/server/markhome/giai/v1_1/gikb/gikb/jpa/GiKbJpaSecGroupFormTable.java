
// Description: Java 25 DbIO implementation for SecGroupForm.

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
 *	GiKbJpaSecGroupFormTable database implementation for SecGroupForm
 */
public class GiKbJpaSecGroupFormTable implements IGiKbSecGroupFormTable
{
	protected GiKbJpaSchema schema;


	public GiKbJpaSecGroupFormTable(IGiKbSchema schema) {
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

	protected boolean canCreateSecGroupForm(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfClusterGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), "createsecgroupform");
		}
		return( permissionGranted );
	}

	protected boolean canReadSecGroupForm(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfClusterGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), "readsecgroupform");
		}
		return( permissionGranted );
	}

	protected boolean canUpdateSecGroupForm(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfClusterGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), "updatesecgroupform");
		}
		return( permissionGranted );
	}

	protected boolean canDeleteSecGroupForm(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfClusterGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), "deletesecgroupform");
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
	public IGiKbSecGroupForm createSecGroupForm( IGiKbAuthorization Authorization,
		IGiKbSecGroupForm rec )
	{
		final String S_ProcName = "createSecGroupForm";
		boolean permissionGranted = canCreateSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "createsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "createSecGroupForm", 1, "rec");
		}
		else if (rec instanceof GiKbJpaSecGroupForm) {
			GiKbJpaSecGroupForm jparec = (GiKbJpaSecGroupForm)rec;
			jparec.setCreatedAt(LocalDateTime.now());
			jparec.setUpdatedAt(jparec.getCreatedAt());
			jparec.setCreatedByUserId(Authorization.getSecUserId());
			jparec.setUpdatedByUserId(Authorization.getSecUserId());
			GiKbJpaSecGroupForm retval = schema.getJpaHooksSchema().getSecGroupFormService().create(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "createSecGroupForm", "rec", rec, "GiKbJpaSecGroupForm");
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
	public IGiKbSecGroupForm updateSecGroupForm( IGiKbAuthorization Authorization,
		IGiKbSecGroupForm rec )
	{
		final String S_ProcName = "updateSecGroupForm";
		boolean permissionGranted = canUpdateSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "updateSecGroupForm", 1, "rec");
		}
		else if (rec instanceof GiKbJpaSecGroupForm) {
			GiKbJpaSecGroupForm jparec = (GiKbJpaSecGroupForm)rec;
			jparec.setUpdatedAt(LocalDateTime.now());
			jparec.setUpdatedByUserId(Authorization.getSecUserId());
			GiKbJpaSecGroupForm retval = schema.getJpaHooksSchema().getSecGroupFormService().update(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "updateSecGroupForm", "rec", rec, "GiKbJpaSecGroupForm");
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
	public void deleteSecGroupForm( IGiKbAuthorization Authorization,
		IGiKbSecGroupForm rec )
	{
		final String S_ProcName = "deleteSecGroupForm";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			return;
		}
		if (rec instanceof GiKbJpaSecGroupForm) {
			GiKbJpaSecGroupForm jparec = (GiKbJpaSecGroupForm)rec;
			schema.getJpaHooksSchema().getSecGroupFormService().deleteByIdIdx(jparec.getPKey());
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "deleteSecGroupForm", "rec", rec, "GiKbJpaSecGroupForm");
		}

		throw new CFNotImplementedYetException(getClass(), "deleteSecGroupForm");
	}

	/**
	 *	Delete the SecGroupForm instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupFormId	The SecGroupForm key attribute of the instance generating the id.
	 */
	@Override
	public void deleteSecGroupFormByIdIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		long argSecGroupFormId )
	{
		final String S_ProcName = "deleteSecGroupFormByIdIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByIdIdx(argClusterId,
		argSecGroupFormId);
	}

	/**
	 *	Delete the SecGroupForm instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	@Override
	public void deleteSecGroupFormByIdIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormPKey argKey )
	{
		final String S_ProcName = "deleteSecGroupFormByIdIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByIdIdx(argKey.getRequiredClusterId(),
			argKey.getRequiredSecGroupFormId());
	}

	/**
	 *	Delete the SecGroupForm instances identified by the key ClusterIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 */
	@Override
	public void deleteSecGroupFormByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		final String S_ProcName = "deleteSecGroupFormByClusterIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByClusterIdx(argClusterId);
	}


	/**
	 *	Delete the SecGroupForm instances identified by the key ClusterIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteSecGroupFormByClusterIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormByClusterIdxKey argKey )
	{
		final String S_ProcName = "deleteSecGroupFormByClusterIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByClusterIdx(argKey.getRequiredClusterId());
	}

	/**
	 *	Delete the SecGroupForm instances identified by the key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 */
	@Override
	public void deleteSecGroupFormByGroupIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId )
	{
		final String S_ProcName = "deleteSecGroupFormByGroupIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByGroupIdx(argClusterId,
		argSecGroupId);
	}


	/**
	 *	Delete the SecGroupForm instances identified by the key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteSecGroupFormByGroupIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormByGroupIdxKey argKey )
	{
		final String S_ProcName = "deleteSecGroupFormByGroupIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByGroupIdx(argKey.getRequiredClusterId(),
			argKey.getRequiredSecGroupId());
	}

	/**
	 *	Delete the SecGroupForm instances identified by the key AppIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecGroupForm key attribute of the instance generating the id.
	 */
	@Override
	public void deleteSecGroupFormByAppIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecAppId )
	{
		final String S_ProcName = "deleteSecGroupFormByAppIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByAppIdx(argClusterId,
		argSecAppId);
	}


	/**
	 *	Delete the SecGroupForm instances identified by the key AppIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteSecGroupFormByAppIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormByAppIdxKey argKey )
	{
		final String S_ProcName = "deleteSecGroupFormByAppIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByAppIdx(argKey.getRequiredClusterId(),
			argKey.getRequiredSecAppId());
	}

	/**
	 *	Delete the SecGroupForm instances identified by the key FormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 */
	@Override
	public void deleteSecGroupFormByFormIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecFormId )
	{
		final String S_ProcName = "deleteSecGroupFormByFormIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByFormIdx(argClusterId,
		argSecFormId);
	}


	/**
	 *	Delete the SecGroupForm instances identified by the key FormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteSecGroupFormByFormIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormByFormIdxKey argKey )
	{
		final String S_ProcName = "deleteSecGroupFormByFormIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByFormIdx(argKey.getRequiredClusterId(),
			argKey.getRequiredSecFormId());
	}

	/**
	 *	Delete the SecGroupForm instances identified by the key UFormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 */
	@Override
	public void deleteSecGroupFormByUFormIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId,
		int argSecFormId )
	{
		final String S_ProcName = "deleteSecGroupFormByUFormIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByUFormIdx(argClusterId,
		argSecGroupId,
		argSecFormId);
	}


	/**
	 *	Delete the SecGroupForm instances identified by the key UFormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteSecGroupFormByUFormIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormByUFormIdxKey argKey )
	{
		final String S_ProcName = "deleteSecGroupFormByUFormIdx";
		boolean permissionGranted = canDeleteSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecGroupFormService().deleteByUFormIdx(argKey.getRequiredClusterId(),
			argKey.getRequiredSecGroupId(),
			argKey.getRequiredSecFormId());
	}


	/**
	 *	Read the derived SecGroupForm record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbSecGroupForm readDerived( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormPKey PKey )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbSecGroupForm retval = schema.getJpaHooksSchema().getSecGroupFormService().find(PKey);
		return(retval);
	}

	/**
	 *	Read the derived SecGroupForm record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbSecGroupForm readDerived( IGiKbAuthorization Authorization,
		long argClusterId,
		long argSecGroupFormId )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbSecGroupForm retval = schema.getJpaHooksSchema().getSecGroupFormService().find(argClusterId,
		argSecGroupFormId);
		return(retval);
	}

	/**
	 *	Lock the derived SecGroupForm record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbSecGroupForm lockDerived( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormPKey PKey )
	{
		final String S_ProcName = "lockDerived";
		boolean permissionGranted = canUpdateSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbSecGroupForm retval = schema.getJpaHooksSchema().getSecGroupFormService().lockByIdIdx(PKey);
		return(retval);
	}

	/**
	 *	Read all SecGroupForm instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbSecGroupForm[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllDerived";
		boolean permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		List<GiKbJpaSecGroupForm> retlist = schema.getJpaHooksSchema().getSecGroupFormService().findAll();
		IGiKbSecGroupForm[] retset = new IGiKbSecGroupForm[retlist.size()];
		int idx = 0;
		for (GiKbJpaSecGroupForm cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived SecGroupForm record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbSecGroupForm readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		long argSecGroupFormId )
	{
		final String S_ProcName = "readDerivedByIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbSecGroupForm retval = schema.getJpaHooksSchema().getSecGroupFormService().find(argClusterId,
		argSecGroupFormId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbCluster cluster = retval.getRequiredOwnerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfClusterGroup(Authorization.getSecUserId(), effClusterId, "readsecgroupform")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived SecGroupForm record instances identified by the duplicate key ClusterIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbSecGroupForm[] readDerivedByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		final String S_ProcName = "readDerivedByClusterIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaSecGroupForm> retlist = schema.getJpaHooksSchema().getSecGroupFormService().findByClusterIdx(argClusterId);
		IGiKbSecGroupForm[] retset = new IGiKbSecGroupForm[retlist.size()];
		int idx = 0;
		for (GiKbJpaSecGroupForm cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived SecGroupForm record instances identified by the duplicate key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbSecGroupForm[] readDerivedByGroupIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId )
	{
		final String S_ProcName = "readDerivedByGroupIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaSecGroupForm> retlist = schema.getJpaHooksSchema().getSecGroupFormService().findByGroupIdx(argClusterId,
		argSecGroupId);
		IGiKbSecGroupForm[] retset = new IGiKbSecGroupForm[retlist.size()];
		int idx = 0;
		for (GiKbJpaSecGroupForm cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived SecGroupForm record instances identified by the duplicate key AppIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbSecGroupForm[] readDerivedByAppIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecAppId )
	{
		final String S_ProcName = "readDerivedByAppIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaSecGroupForm> retlist = schema.getJpaHooksSchema().getSecGroupFormService().findByAppIdx(argClusterId,
		argSecAppId);
		IGiKbSecGroupForm[] retset = new IGiKbSecGroupForm[retlist.size()];
		int idx = 0;
		for (GiKbJpaSecGroupForm cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived SecGroupForm record instances identified by the duplicate key FormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbSecGroupForm[] readDerivedByFormIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecFormId )
	{
		final String S_ProcName = "readDerivedByFormIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaSecGroupForm> retlist = schema.getJpaHooksSchema().getSecGroupFormService().findByFormIdx(argClusterId,
		argSecFormId);
		IGiKbSecGroupForm[] retset = new IGiKbSecGroupForm[retlist.size()];
		int idx = 0;
		for (GiKbJpaSecGroupForm cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived SecGroupForm record instance identified by the unique key UFormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbSecGroupForm readDerivedByUFormIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId,
		int argSecFormId )
	{
		final String S_ProcName = "readDerivedByUFormIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbSecGroupForm retval = schema.getJpaHooksSchema().getSecGroupFormService().findByUFormIdx(argClusterId,
		argSecGroupId,
		argSecFormId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbCluster cluster = retval.getRequiredOwnerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfClusterGroup(Authorization.getSecUserId(), effClusterId, "readsecgroupform")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read the specific SecGroupForm record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecGroupForm readRec( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormPKey PKey )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec");
	}

	/**
	 *	Read the specific SecGroupForm record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecGroupForm readRec( IGiKbAuthorization Authorization,
		long argClusterId,
		long argSecGroupFormId )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec-args");
	}

	/**
	 *	Lock the specific SecGroupForm record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecGroupForm instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecGroupForm lockRec( IGiKbAuthorization Authorization,
		IGiKbSecGroupFormPKey PKey )
	{
		final String S_ProcName = "lockRec";
		boolean permissionGranted = canUpdateSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatesecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "lockRec");
	}

	/**
	 *	Read all the specific SecGroupForm record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific SecGroupForm instances in the database accessible for the Authorization.
	 */
	@Override
	public IGiKbSecGroupForm[] readAllRec( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllRec";
		boolean permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readAllRec");
	}


	/**
	 *	Read the specific SecGroupForm record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecGroupForm readRecByIdIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		long argSecGroupFormId )
	{
		final String S_ProcName = "readRecByIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByIdIdx");
	}

	/**
	 *	Read an array of the specific SecGroupForm record instances identified by the duplicate key ClusterIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecGroupForm[] readRecByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		final String S_ProcName = "readRecByClusterIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByClusterIdx");
	}

	/**
	 *	Read an array of the specific SecGroupForm record instances identified by the duplicate key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecGroupForm[] readRecByGroupIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId )
	{
		final String S_ProcName = "readRecByGroupIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGroupIdx");
	}

	/**
	 *	Read an array of the specific SecGroupForm record instances identified by the duplicate key AppIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecAppId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecGroupForm[] readRecByAppIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecAppId )
	{
		final String S_ProcName = "readRecByAppIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByAppIdx");
	}

	/**
	 *	Read an array of the specific SecGroupForm record instances identified by the duplicate key FormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecGroupForm[] readRecByFormIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecFormId )
	{
		final String S_ProcName = "readRecByFormIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByFormIdx");
	}

	/**
	 *	Read the specific SecGroupForm record instance identified by the unique key UFormIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ClusterId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecGroupId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@param	SecFormId	The SecGroupForm key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecGroupForm readRecByUFormIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId,
		int argSecFormId )
	{
		final String S_ProcName = "readRecByUFormIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecGroupForm(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecgroupform", IGiKbSchema.SCHEMA_NAME, IGiKbSecGroupFormTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByUFormIdx");
	}
}
