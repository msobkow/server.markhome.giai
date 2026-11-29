
// Description: Java 25 DbIO implementation for GenFile.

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
 *	GiKbJpaGenFileTable database implementation for GenFile
 */
public class GiKbJpaGenFileTable implements IGiKbGenFileTable
{
	protected GiKbJpaSchema schema;


	public GiKbJpaGenFileTable(IGiKbSchema schema) {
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

	protected boolean canCreateGenFile(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "creategenfile");
		}
		return( permissionGranted );
	}

	protected boolean canReadGenFile(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "readgenfile");
		}
		return( permissionGranted );
	}

	protected boolean canUpdateGenFile(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "updategenfile");
		}
		return( permissionGranted );
	}

	protected boolean canDeleteGenFile(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "deletegenfile");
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
	public IGiKbGenFile createGenFile( IGiKbAuthorization Authorization,
		IGiKbGenFile rec )
	{
		final String S_ProcName = "createGenFile";
		boolean permissionGranted = canCreateGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "creategenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "createGenFile", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGenFile) {
			GiKbJpaGenFile jparec = (GiKbJpaGenFile)rec;
			GiKbJpaGenFile retval = schema.getJpaHooksSchema().getGenFileService().create(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "createGenFile", "rec", rec, "GiKbJpaGenFile");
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
	public IGiKbGenFile updateGenFile( IGiKbAuthorization Authorization,
		IGiKbGenFile rec )
	{
		final String S_ProcName = "updateGenFile";
		boolean permissionGranted = canUpdateGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "updateGenFile", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGenFile) {
			GiKbJpaGenFile jparec = (GiKbJpaGenFile)rec;
			GiKbJpaGenFile retval = schema.getJpaHooksSchema().getGenFileService().update(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "updateGenFile", "rec", rec, "GiKbJpaGenFile");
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
	public void deleteGenFile( IGiKbAuthorization Authorization,
		IGiKbGenFile rec )
	{
		final String S_ProcName = "deleteGenFile";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			return;
		}
		if (rec instanceof GiKbJpaGenFile) {
			GiKbJpaGenFile jparec = (GiKbJpaGenFile)rec;
			schema.getJpaHooksSchema().getGenFileService().deleteByItemIdIdx(jparec.getPKey());
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "deleteGenFile", "rec", rec, "GiKbJpaGenFile");
		}

		throw new CFNotImplementedYetException(getClass(), "deleteGenFile");
	}

	/**
	 *	Delete the GenFile instances identified by the key XSrcBundle.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SourceBundleTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByXSrcBundle( IGiKbAuthorization Authorization,
		Long argSourceBundleTenantId,
		Long argSourceBundleGelCacheId,
		Long argSourceBundleGelId )
	{
		final String S_ProcName = "deleteGenFileByXSrcBundle";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXSrcBundle(argSourceBundleTenantId,
		argSourceBundleGelCacheId,
		argSourceBundleGelId);
	}


	/**
	 *	Delete the GenFile instances identified by the key XSrcBundle.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByXSrcBundle( IGiKbAuthorization Authorization,
		IGiKbGenFileByXSrcBundleKey argKey )
	{
		final String S_ProcName = "deleteGenFileByXSrcBundle";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXSrcBundle(argKey.getOptionalSourceBundleTenantId(),
			argKey.getOptionalSourceBundleGelCacheId(),
			argKey.getOptionalSourceBundleGelId());
	}

	/**
	 *	Delete the GenFile instances identified by the key XModName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ModuleNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByXModName( IGiKbAuthorization Authorization,
		Long argModuleNameTenantId,
		Long argModuleNameGelCacheId,
		Long argModuleNameGelId )
	{
		final String S_ProcName = "deleteGenFileByXModName";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXModName(argModuleNameTenantId,
		argModuleNameGelCacheId,
		argModuleNameGelId);
	}


	/**
	 *	Delete the GenFile instances identified by the key XModName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByXModName( IGiKbAuthorization Authorization,
		IGiKbGenFileByXModNameKey argKey )
	{
		final String S_ProcName = "deleteGenFileByXModName";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXModName(argKey.getOptionalModuleNameTenantId(),
			argKey.getOptionalModuleNameGelCacheId(),
			argKey.getOptionalModuleNameGelId());
	}

	/**
	 *	Delete the GenFile instances identified by the key XBasePkg.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BasePackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByXBasePkg( IGiKbAuthorization Authorization,
		Long argBasePackageTenantId,
		Long argBasePackageGelCacheId,
		Long argBasePackageGelId )
	{
		final String S_ProcName = "deleteGenFileByXBasePkg";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXBasePkg(argBasePackageTenantId,
		argBasePackageGelCacheId,
		argBasePackageGelId);
	}


	/**
	 *	Delete the GenFile instances identified by the key XBasePkg.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByXBasePkg( IGiKbAuthorization Authorization,
		IGiKbGenFileByXBasePkgKey argKey )
	{
		final String S_ProcName = "deleteGenFileByXBasePkg";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXBasePkg(argKey.getOptionalBasePackageTenantId(),
			argKey.getOptionalBasePackageGelCacheId(),
			argKey.getOptionalBasePackageGelId());
	}

	/**
	 *	Delete the GenFile instances identified by the key XSubPkg.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SubPackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByXSubPkg( IGiKbAuthorization Authorization,
		Long argSubPackageTenantId,
		Long argSubPackageGelCacheId,
		Long argSubPackageGelId )
	{
		final String S_ProcName = "deleteGenFileByXSubPkg";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXSubPkg(argSubPackageTenantId,
		argSubPackageGelCacheId,
		argSubPackageGelId);
	}


	/**
	 *	Delete the GenFile instances identified by the key XSubPkg.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByXSubPkg( IGiKbAuthorization Authorization,
		IGiKbGenFileByXSubPkgKey argKey )
	{
		final String S_ProcName = "deleteGenFileByXSubPkg";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXSubPkg(argKey.getOptionalSubPackageTenantId(),
			argKey.getOptionalSubPackageGelCacheId(),
			argKey.getOptionalSubPackageGelId());
	}

	/**
	 *	Delete the GenFile instances identified by the key XExpClsName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpansionClassNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByXExpClsName( IGiKbAuthorization Authorization,
		Long argExpansionClassNameTenantId,
		Long argExpansionClassNameGelCacheId,
		Long argExpansionClassNameGelId )
	{
		final String S_ProcName = "deleteGenFileByXExpClsName";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXExpClsName(argExpansionClassNameTenantId,
		argExpansionClassNameGelCacheId,
		argExpansionClassNameGelId);
	}


	/**
	 *	Delete the GenFile instances identified by the key XExpClsName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByXExpClsName( IGiKbAuthorization Authorization,
		IGiKbGenFileByXExpClsNameKey argKey )
	{
		final String S_ProcName = "deleteGenFileByXExpClsName";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXExpClsName(argKey.getOptionalExpansionClassNameTenantId(),
			argKey.getOptionalExpansionClassNameGelCacheId(),
			argKey.getOptionalExpansionClassNameGelId());
	}

	/**
	 *	Delete the GenFile instances identified by the key XExpKeyName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpansionKeyNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByXExpKeyName( IGiKbAuthorization Authorization,
		Long argExpansionKeyNameTenantId,
		Long argExpansionKeyNameGelCacheId,
		Long argExpansionKeyNameGelId )
	{
		final String S_ProcName = "deleteGenFileByXExpKeyName";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXExpKeyName(argExpansionKeyNameTenantId,
		argExpansionKeyNameGelCacheId,
		argExpansionKeyNameGelId);
	}


	/**
	 *	Delete the GenFile instances identified by the key XExpKeyName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByXExpKeyName( IGiKbAuthorization Authorization,
		IGiKbGenFileByXExpKeyNameKey argKey )
	{
		final String S_ProcName = "deleteGenFileByXExpKeyName";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXExpKeyName(argKey.getOptionalExpansionKeyNameTenantId(),
			argKey.getOptionalExpansionKeyNameGelCacheId(),
			argKey.getOptionalExpansionKeyNameGelId());
	}

	/**
	 *	Delete the GenFile instances identified by the key XExpFileName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpansionFileNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByXExpFileName( IGiKbAuthorization Authorization,
		Long argExpansionFileNameTenantId,
		Long argExpansionFileNameGelCacheId,
		Long argExpansionFileNameGelId )
	{
		final String S_ProcName = "deleteGenFileByXExpFileName";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXExpFileName(argExpansionFileNameTenantId,
		argExpansionFileNameGelCacheId,
		argExpansionFileNameGelId);
	}


	/**
	 *	Delete the GenFile instances identified by the key XExpFileName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByXExpFileName( IGiKbAuthorization Authorization,
		IGiKbGenFileByXExpFileNameKey argKey )
	{
		final String S_ProcName = "deleteGenFileByXExpFileName";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByXExpFileName(argKey.getOptionalExpansionFileNameTenantId(),
			argKey.getOptionalExpansionFileNameGelCacheId(),
			argKey.getOptionalExpansionFileNameGelId());
	}

	/**
	 *	Delete the GenFile instances identified by the key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BodyTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByBodyIdx( IGiKbAuthorization Authorization,
		Long argBodyTenantId,
		Long argBodyGelCacheId,
		Long argBodyGelId )
	{
		final String S_ProcName = "deleteGenFileByBodyIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByBodyIdx(argBodyTenantId,
		argBodyGelCacheId,
		argBodyGelId);
	}


	/**
	 *	Delete the GenFile instances identified by the key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByBodyIdx( IGiKbAuthorization Authorization,
		IGiKbGenRuleByBodyIdxKey argKey )
	{
		final String S_ProcName = "deleteGenFileByBodyIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByBodyIdx(argKey.getOptionalBodyTenantId(),
			argKey.getOptionalBodyGelCacheId(),
			argKey.getOptionalBodyGelId());
	}

	/**
	 *	Delete the GenFile instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByItemIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "deleteGenFileByItemIdIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByItemIdIdx(argTenantId,
		argCartridgeId,
		argItemId);
	}

	/**
	 *	Delete the GenFile instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	@Override
	public void deleteGenFileByItemIdIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey argKey )
	{
		final String S_ProcName = "deleteGenFileByItemIdIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByItemIdIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredCartridgeId(),
			argKey.getRequiredItemId());
	}

	/**
	 *	Delete the GenFile instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "deleteGenFileByTenantIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByTenantIdx(argTenantId);
	}


	/**
	 *	Delete the GenFile instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGenFileByTenantIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByTenantIdx(argKey.getRequiredTenantId());
	}

	/**
	 *	Delete the GenFile instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		final String S_ProcName = "deleteGenFileByCartIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByCartIdx(argTenantId,
		argCartridgeId);
	}


	/**
	 *	Delete the GenFile instances identified by the key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByCartIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByCartIdxKey argKey )
	{
		final String S_ProcName = "deleteGenFileByCartIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByCartIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredCartridgeId());
	}

	/**
	 *	Delete the GenFile instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		final String S_ProcName = "deleteGenFileByRuleTypeIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByRuleTypeIdx(argRuleTypeId);
	}


	/**
	 *	Delete the GenFile instances identified by the key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByRuleTypeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByRuleTypeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenFileByRuleTypeIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByRuleTypeIdx(argKey.getRequiredRuleTypeId());
	}

	/**
	 *	Delete the GenFile instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		final String S_ProcName = "deleteGenFileByToolSetIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByToolSetIdx(argToolSetId);
	}


	/**
	 *	Delete the GenFile instances identified by the key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByToolSetIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByToolSetIdxKey argKey )
	{
		final String S_ProcName = "deleteGenFileByToolSetIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByToolSetIdx(argKey.getRequiredToolSetId());
	}

	/**
	 *	Delete the GenFile instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		final String S_ProcName = "deleteGenFileByScopeIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByScopeIdx(argScopeDefId);
	}


	/**
	 *	Delete the GenFile instances identified by the key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByScopeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByScopeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenFileByScopeIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByScopeIdx(argKey.getOptionalScopeDefId());
	}

	/**
	 *	Delete the GenFile instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		final String S_ProcName = "deleteGenFileByGenDefIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByGenDefIdx(argGenDefId);
	}


	/**
	 *	Delete the GenFile instances identified by the key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByGenDefIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGenDefIdxKey argKey )
	{
		final String S_ProcName = "deleteGenFileByGenDefIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByGenDefIdx(argKey.getRequiredGenDefId());
	}

	/**
	 *	Delete the GenFile instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		final String S_ProcName = "deleteGenFileByAltIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByAltIdx(argName,
		argToolSetId,
		argScopeDefId,
		argGenDefId);
	}


	/**
	 *	Delete the GenFile instances identified by the key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByAltIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByAltIdxKey argKey )
	{
		final String S_ProcName = "deleteGenFileByAltIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByAltIdx(argKey.getRequiredName(),
			argKey.getRequiredToolSetId(),
			argKey.getOptionalScopeDefId(),
			argKey.getRequiredGenDefId());
	}

	/**
	 *	Delete the GenFile instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		final String S_ProcName = "deleteGenFileByGelExecIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByGelExecIdx(argGelExecutableTenantId,
		argGelExecutableGelCacheId,
		argGelExecutableId);
	}


	/**
	 *	Delete the GenFile instances identified by the key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByGelExecIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGelExecIdxKey argKey )
	{
		final String S_ProcName = "deleteGenFileByGelExecIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByGelExecIdx(argKey.getOptionalGelExecutableTenantId(),
			argKey.getOptionalGelExecutableGelCacheId(),
			argKey.getOptionalGelExecutableId());
	}

	/**
	 *	Delete the GenFile instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenFile key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGenFileByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		final String S_ProcName = "deleteGenFileByProbeIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByProbeIdx(argProbeTenantId,
		argProbeCartridgeId,
		argProbeGenItemId);
	}


	/**
	 *	Delete the GenFile instances identified by the key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGenFileByProbeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByProbeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenFileByProbeIdx";
		boolean permissionGranted = canDeleteGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGenFileService().deleteByProbeIdx(argKey.getOptionalProbeTenantId(),
			argKey.getOptionalProbeCartridgeId(),
			argKey.getOptionalProbeGenItemId());
	}


	/**
	 *	Read the derived GenFile record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenFile instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenFile readDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGenFile retval = schema.getJpaHooksSchema().getGenFileService().find(PKey);
		return(retval);
	}

	/**
	 *	Read the derived GenFile record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenFile readDerived( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGenFile retval = schema.getJpaHooksSchema().getGenFileService().find(argTenantId,
		argCartridgeId,
		argItemId);
		return(retval);
	}

	/**
	 *	Lock the derived GenFile record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenFile instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenFile lockDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockDerived";
		boolean permissionGranted = canUpdateGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGenFile retval = schema.getJpaHooksSchema().getGenFileService().lockByItemIdIdx(PKey);
		return(retval);
	}

	/**
	 *	Read all GenFile instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllDerived";
		boolean permissionGranted = canReadGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findAll();
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived GenFile record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenFile readDerivedByItemIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readDerivedByItemIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbGenFile retval = schema.getJpaHooksSchema().getGenFileService().find(argTenantId,
		argCartridgeId,
		argItemId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readgenfile")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readDerivedByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByTenantIdx(argTenantId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		final String S_ProcName = "readDerivedByCartIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByCartIdx(argTenantId,
		argCartridgeId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		final String S_ProcName = "readDerivedByRuleTypeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByRuleTypeIdx(argRuleTypeId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		final String S_ProcName = "readDerivedByToolSetIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByToolSetIdx(argToolSetId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		final String S_ProcName = "readDerivedByScopeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByScopeIdx(argScopeDefId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		final String S_ProcName = "readDerivedByGenDefIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByGenDefIdx(argGenDefId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived GenFile record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGenFile readDerivedByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		final String S_ProcName = "readDerivedByAltIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbGenFile retval = schema.getJpaHooksSchema().getGenFileService().findByAltIdx(argName,
		argToolSetId,
		argScopeDefId,
		argGenDefId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readgenfile")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		final String S_ProcName = "readDerivedByGelExecIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByGelExecIdx(argGelExecutableTenantId,
		argGelExecutableGelCacheId,
		argGelExecutableId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		final String S_ProcName = "readDerivedByProbeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByProbeIdx(argProbeTenantId,
		argProbeCartridgeId,
		argProbeGenItemId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BodyTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByBodyIdx( IGiKbAuthorization Authorization,
		Long argBodyTenantId,
		Long argBodyGelCacheId,
		Long argBodyGelId )
	{
		final String S_ProcName = "readDerivedByBodyIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByBodyIdx(argBodyTenantId,
		argBodyGelCacheId,
		argBodyGelId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key XSrcBundle.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SourceBundleTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByXSrcBundle( IGiKbAuthorization Authorization,
		Long argSourceBundleTenantId,
		Long argSourceBundleGelCacheId,
		Long argSourceBundleGelId )
	{
		final String S_ProcName = "readDerivedByXSrcBundle";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByXSrcBundle(argSourceBundleTenantId,
		argSourceBundleGelCacheId,
		argSourceBundleGelId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key XModName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ModuleNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByXModName( IGiKbAuthorization Authorization,
		Long argModuleNameTenantId,
		Long argModuleNameGelCacheId,
		Long argModuleNameGelId )
	{
		final String S_ProcName = "readDerivedByXModName";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByXModName(argModuleNameTenantId,
		argModuleNameGelCacheId,
		argModuleNameGelId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key XBasePkg.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BasePackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByXBasePkg( IGiKbAuthorization Authorization,
		Long argBasePackageTenantId,
		Long argBasePackageGelCacheId,
		Long argBasePackageGelId )
	{
		final String S_ProcName = "readDerivedByXBasePkg";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByXBasePkg(argBasePackageTenantId,
		argBasePackageGelCacheId,
		argBasePackageGelId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key XSubPkg.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SubPackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByXSubPkg( IGiKbAuthorization Authorization,
		Long argSubPackageTenantId,
		Long argSubPackageGelCacheId,
		Long argSubPackageGelId )
	{
		final String S_ProcName = "readDerivedByXSubPkg";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByXSubPkg(argSubPackageTenantId,
		argSubPackageGelCacheId,
		argSubPackageGelId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key XExpClsName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpansionClassNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByXExpClsName( IGiKbAuthorization Authorization,
		Long argExpansionClassNameTenantId,
		Long argExpansionClassNameGelCacheId,
		Long argExpansionClassNameGelId )
	{
		final String S_ProcName = "readDerivedByXExpClsName";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByXExpClsName(argExpansionClassNameTenantId,
		argExpansionClassNameGelCacheId,
		argExpansionClassNameGelId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key XExpKeyName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpansionKeyNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByXExpKeyName( IGiKbAuthorization Authorization,
		Long argExpansionKeyNameTenantId,
		Long argExpansionKeyNameGelCacheId,
		Long argExpansionKeyNameGelId )
	{
		final String S_ProcName = "readDerivedByXExpKeyName";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByXExpKeyName(argExpansionKeyNameTenantId,
		argExpansionKeyNameGelCacheId,
		argExpansionKeyNameGelId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GenFile record instances identified by the duplicate key XExpFileName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpansionFileNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGenFile[] readDerivedByXExpFileName( IGiKbAuthorization Authorization,
		Long argExpansionFileNameTenantId,
		Long argExpansionFileNameGelCacheId,
		Long argExpansionFileNameGelId )
	{
		final String S_ProcName = "readDerivedByXExpFileName";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGenFile> retlist = schema.getJpaHooksSchema().getGenFileService().findByXExpFileName(argExpansionFileNameTenantId,
		argExpansionFileNameGelCacheId,
		argExpansionFileNameGelId);
		IGiKbGenFile[] retset = new IGiKbGenFile[retlist.size()];
		int idx = 0;
		for (GiKbJpaGenFile cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the specific GenFile record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenFile instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile readRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec");
	}

	/**
	 *	Read the specific GenFile record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenFile instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile readRec( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec-args");
	}

	/**
	 *	Lock the specific GenFile record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GenFile instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile lockRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockRec";
		boolean permissionGranted = canUpdateGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "lockRec");
	}

	/**
	 *	Read all the specific GenFile record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GenFile instances in the database accessible for the Authorization.
	 */
	@Override
	public IGiKbGenFile[] readAllRec( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllRec";
		boolean permissionGranted = canReadGenFile(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readAllRec");
	}


	/**
	 *	Read the specific GenFile record instance identified by the unique key ItemIdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ItemId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile readRecByItemIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId,
		long argItemId )
	{
		final String S_ProcName = "readRecByItemIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByItemIdIdx");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readRecByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByTenantIdx");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key CartIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	CartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		final String S_ProcName = "readRecByCartIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByCartIdx");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key RuleTypeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RuleTypeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		final String S_ProcName = "readRecByRuleTypeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByRuleTypeIdx");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key ToolSetIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		final String S_ProcName = "readRecByToolSetIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByToolSetIdx");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key ScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		final String S_ProcName = "readRecByScopeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByScopeIdx");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key GenDefIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		final String S_ProcName = "readRecByGenDefIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGenDefIdx");
	}

	/**
	 *	Read the specific GenFile record instance identified by the unique key AltIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	Name	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ToolSetId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ScopeDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GenDefId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile readRecByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		final String S_ProcName = "readRecByAltIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByAltIdx");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key GelExecIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	GelExecutableTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	GelExecutableId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		final String S_ProcName = "readRecByGelExecIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGelExecIdx");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key ProbeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ProbeTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeCartridgeId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ProbeGenItemId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		final String S_ProcName = "readRecByProbeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByProbeIdx");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key BodyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BodyTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BodyGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByBodyIdx( IGiKbAuthorization Authorization,
		Long argBodyTenantId,
		Long argBodyGelCacheId,
		Long argBodyGelId )
	{
		final String S_ProcName = "readRecByBodyIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByBodyIdx");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key XSrcBundle.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SourceBundleTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SourceBundleGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByXSrcBundle( IGiKbAuthorization Authorization,
		Long argSourceBundleTenantId,
		Long argSourceBundleGelCacheId,
		Long argSourceBundleGelId )
	{
		final String S_ProcName = "readRecByXSrcBundle";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByXSrcBundle");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key XModName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ModuleNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ModuleNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByXModName( IGiKbAuthorization Authorization,
		Long argModuleNameTenantId,
		Long argModuleNameGelCacheId,
		Long argModuleNameGelId )
	{
		final String S_ProcName = "readRecByXModName";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByXModName");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key XBasePkg.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	BasePackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	BasePackageGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByXBasePkg( IGiKbAuthorization Authorization,
		Long argBasePackageTenantId,
		Long argBasePackageGelCacheId,
		Long argBasePackageGelId )
	{
		final String S_ProcName = "readRecByXBasePkg";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByXBasePkg");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key XSubPkg.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SubPackageTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	SubPackageGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByXSubPkg( IGiKbAuthorization Authorization,
		Long argSubPackageTenantId,
		Long argSubPackageGelCacheId,
		Long argSubPackageGelId )
	{
		final String S_ProcName = "readRecByXSubPkg";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByXSubPkg");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key XExpClsName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpansionClassNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionClassNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByXExpClsName( IGiKbAuthorization Authorization,
		Long argExpansionClassNameTenantId,
		Long argExpansionClassNameGelCacheId,
		Long argExpansionClassNameGelId )
	{
		final String S_ProcName = "readRecByXExpClsName";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByXExpClsName");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key XExpKeyName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpansionKeyNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionKeyNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByXExpKeyName( IGiKbAuthorization Authorization,
		Long argExpansionKeyNameTenantId,
		Long argExpansionKeyNameGelCacheId,
		Long argExpansionKeyNameGelId )
	{
		final String S_ProcName = "readRecByXExpKeyName";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByXExpKeyName");
	}

	/**
	 *	Read an array of the specific GenFile record instances identified by the duplicate key XExpFileName.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ExpansionFileNameTenantId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelCacheId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@param	ExpansionFileNameGelId	The GenFile key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGenFile[] readRecByXExpFileName( IGiKbAuthorization Authorization,
		Long argExpansionFileNameTenantId,
		Long argExpansionFileNameGelCacheId,
		Long argExpansionFileNameGelId )
	{
		final String S_ProcName = "readRecByXExpFileName";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGenFile(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgenfile", IGiKbSchema.SCHEMA_NAME, IGiKbGenFileTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByXExpFileName");
	}
}
