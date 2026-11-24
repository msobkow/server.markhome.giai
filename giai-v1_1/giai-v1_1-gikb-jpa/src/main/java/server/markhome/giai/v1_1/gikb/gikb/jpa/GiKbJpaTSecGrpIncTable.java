
// Description: Java 25 DbIO implementation for TSecGrpInc.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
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
 *	GiKbJpaTSecGrpIncTable database implementation for TSecGrpInc
 */
public class GiKbJpaTSecGrpIncTable implements IGiKbTSecGrpIncTable
{
	protected GiKbJpaSchema schema;


	public GiKbJpaTSecGrpIncTable(IGiKbSchema schema) {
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

	protected boolean canCreateTSecGrpInc(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "createtsecgrpinc");
		}
		return( permissionGranted );
	}

	protected boolean canReadTSecGrpInc(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "readtsecgrpinc");
		}
		return( permissionGranted );
	}

	protected boolean canUpdateTSecGrpInc(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "updatetsecgrpinc");
		}
		return( permissionGranted );
	}

	protected boolean canDeleteTSecGrpInc(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "deletetsecgrpinc");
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
	public IGiKbTSecGrpInc createTSecGrpInc( IGiKbAuthorization Authorization,
		IGiKbTSecGrpInc rec )
	{
		final String S_ProcName = "createTSecGrpInc";
		boolean permissionGranted = canCreateTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "createtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "createTSecGrpInc", 1, "rec");
		}
		else if (rec instanceof GiKbJpaTSecGrpInc) {
			GiKbJpaTSecGrpInc jparec = (GiKbJpaTSecGrpInc)rec;
			jparec.setCreatedAt(LocalDateTime.now());
			jparec.setUpdatedAt(jparec.getCreatedAt());
			jparec.setCreatedByUserId(Authorization.getSecUserId());
			jparec.setUpdatedByUserId(Authorization.getSecUserId());
			GiKbJpaTSecGrpInc retval = schema.getJpaHooksSchema().getTSecGrpIncService().create(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "createTSecGrpInc", "rec", rec, "GiKbJpaTSecGrpInc");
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
	public IGiKbTSecGrpInc updateTSecGrpInc( IGiKbAuthorization Authorization,
		IGiKbTSecGrpInc rec )
	{
		final String S_ProcName = "updateTSecGrpInc";
		boolean permissionGranted = canUpdateTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "updateTSecGrpInc", 1, "rec");
		}
		else if (rec instanceof GiKbJpaTSecGrpInc) {
			GiKbJpaTSecGrpInc jparec = (GiKbJpaTSecGrpInc)rec;
			jparec.setUpdatedAt(LocalDateTime.now());
			jparec.setUpdatedByUserId(Authorization.getSecUserId());
			GiKbJpaTSecGrpInc retval = schema.getJpaHooksSchema().getTSecGrpIncService().update(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "updateTSecGrpInc", "rec", rec, "GiKbJpaTSecGrpInc");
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
	public void deleteTSecGrpInc( IGiKbAuthorization Authorization,
		IGiKbTSecGrpInc rec )
	{
		final String S_ProcName = "deleteTSecGrpInc";
		boolean permissionGranted = canDeleteTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			return;
		}
		if (rec instanceof GiKbJpaTSecGrpInc) {
			GiKbJpaTSecGrpInc jparec = (GiKbJpaTSecGrpInc)rec;
			schema.getJpaHooksSchema().getTSecGrpIncService().deleteByIdIdx(jparec.getPKey());
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "deleteTSecGrpInc", "rec", rec, "GiKbJpaTSecGrpInc");
		}

		throw new CFNotImplementedYetException(getClass(), "deleteTSecGrpInc");
	}

	/**
	 *	Delete the TSecGrpInc instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	TSecGrpIncId	The TSecGrpInc key attribute of the instance generating the id.
	 */
	@Override
	public void deleteTSecGrpIncByIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argTSecGrpIncId )
	{
		final String S_ProcName = "deleteTSecGrpIncByIdIdx";
		boolean permissionGranted = canDeleteTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGrpIncService().deleteByIdIdx(argTenantId,
		argTSecGrpIncId);
	}

	/**
	 *	Delete the TSecGrpInc instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	@Override
	public void deleteTSecGrpIncByIdIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncPKey argKey )
	{
		final String S_ProcName = "deleteTSecGrpIncByIdIdx";
		boolean permissionGranted = canDeleteTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGrpIncService().deleteByIdIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredTSecGrpIncId());
	}

	/**
	 *	Delete the TSecGrpInc instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 */
	@Override
	public void deleteTSecGrpIncByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "deleteTSecGrpIncByTenantIdx";
		boolean permissionGranted = canDeleteTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGrpIncService().deleteByTenantIdx(argTenantId);
	}


	/**
	 *	Delete the TSecGrpInc instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteTSecGrpIncByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteTSecGrpIncByTenantIdx";
		boolean permissionGranted = canDeleteTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGrpIncService().deleteByTenantIdx(argKey.getRequiredTenantId());
	}

	/**
	 *	Delete the TSecGrpInc instances identified by the key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	TSecGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 */
	@Override
	public void deleteTSecGrpIncByGroupIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId )
	{
		final String S_ProcName = "deleteTSecGrpIncByGroupIdx";
		boolean permissionGranted = canDeleteTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGrpIncService().deleteByGroupIdx(argTenantId,
		argTSecGroupId);
	}


	/**
	 *	Delete the TSecGrpInc instances identified by the key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteTSecGrpIncByGroupIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncByGroupIdxKey argKey )
	{
		final String S_ProcName = "deleteTSecGrpIncByGroupIdx";
		boolean permissionGranted = canDeleteTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGrpIncService().deleteByGroupIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredTSecGroupId());
	}

	/**
	 *	Delete the TSecGrpInc instances identified by the key IncludeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	IncludeGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 */
	@Override
	public void deleteTSecGrpIncByIncludeIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argIncludeGroupId )
	{
		final String S_ProcName = "deleteTSecGrpIncByIncludeIdx";
		boolean permissionGranted = canDeleteTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGrpIncService().deleteByIncludeIdx(argTenantId,
		argIncludeGroupId);
	}


	/**
	 *	Delete the TSecGrpInc instances identified by the key IncludeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteTSecGrpIncByIncludeIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncByIncludeIdxKey argKey )
	{
		final String S_ProcName = "deleteTSecGrpIncByIncludeIdx";
		boolean permissionGranted = canDeleteTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGrpIncService().deleteByIncludeIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredIncludeGroupId());
	}

	/**
	 *	Delete the TSecGrpInc instances identified by the key UIncludeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	TSecGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	IncludeGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 */
	@Override
	public void deleteTSecGrpIncByUIncludeIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId,
		int argIncludeGroupId )
	{
		final String S_ProcName = "deleteTSecGrpIncByUIncludeIdx";
		boolean permissionGranted = canDeleteTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGrpIncService().deleteByUIncludeIdx(argTenantId,
		argTSecGroupId,
		argIncludeGroupId);
	}


	/**
	 *	Delete the TSecGrpInc instances identified by the key UIncludeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteTSecGrpIncByUIncludeIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncByUIncludeIdxKey argKey )
	{
		final String S_ProcName = "deleteTSecGrpIncByUIncludeIdx";
		boolean permissionGranted = canDeleteTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGrpIncService().deleteByUIncludeIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredTSecGroupId(),
			argKey.getRequiredIncludeGroupId());
	}


	/**
	 *	Read the derived TSecGrpInc record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the TSecGrpInc instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbTSecGrpInc readDerived( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncPKey PKey )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbTSecGrpInc retval = schema.getJpaHooksSchema().getTSecGrpIncService().find(PKey);
		return(retval);
	}

	/**
	 *	Read the derived TSecGrpInc record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbTSecGrpInc readDerived( IGiKbAuthorization Authorization,
		long argTenantId,
		long argTSecGrpIncId )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbTSecGrpInc retval = schema.getJpaHooksSchema().getTSecGrpIncService().find(argTenantId,
		argTSecGrpIncId);
		return(retval);
	}

	/**
	 *	Lock the derived TSecGrpInc record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the TSecGrpInc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbTSecGrpInc lockDerived( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncPKey PKey )
	{
		final String S_ProcName = "lockDerived";
		boolean permissionGranted = canUpdateTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbTSecGrpInc retval = schema.getJpaHooksSchema().getTSecGrpIncService().lockByIdIdx(PKey);
		return(retval);
	}

	/**
	 *	Read all TSecGrpInc instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbTSecGrpInc[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllDerived";
		boolean permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		List<GiKbJpaTSecGrpInc> retlist = schema.getJpaHooksSchema().getTSecGrpIncService().findAll();
		IGiKbTSecGrpInc[] retset = new IGiKbTSecGrpInc[retlist.size()];
		int idx = 0;
		for (GiKbJpaTSecGrpInc cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived TSecGrpInc record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	TSecGrpIncId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbTSecGrpInc readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argTSecGrpIncId )
	{
		final String S_ProcName = "readDerivedByIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbTSecGrpInc retval = schema.getJpaHooksSchema().getTSecGrpIncService().find(argTenantId,
		argTSecGrpIncId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readtsecgrpinc")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived TSecGrpInc record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbTSecGrpInc[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readDerivedByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaTSecGrpInc> retlist = schema.getJpaHooksSchema().getTSecGrpIncService().findByTenantIdx(argTenantId);
		IGiKbTSecGrpInc[] retset = new IGiKbTSecGrpInc[retlist.size()];
		int idx = 0;
		for (GiKbJpaTSecGrpInc cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived TSecGrpInc record instances identified by the duplicate key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	TSecGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbTSecGrpInc[] readDerivedByGroupIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId )
	{
		final String S_ProcName = "readDerivedByGroupIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaTSecGrpInc> retlist = schema.getJpaHooksSchema().getTSecGrpIncService().findByGroupIdx(argTenantId,
		argTSecGroupId);
		IGiKbTSecGrpInc[] retset = new IGiKbTSecGrpInc[retlist.size()];
		int idx = 0;
		for (GiKbJpaTSecGrpInc cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived TSecGrpInc record instances identified by the duplicate key IncludeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	IncludeGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbTSecGrpInc[] readDerivedByIncludeIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argIncludeGroupId )
	{
		final String S_ProcName = "readDerivedByIncludeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaTSecGrpInc> retlist = schema.getJpaHooksSchema().getTSecGrpIncService().findByIncludeIdx(argTenantId,
		argIncludeGroupId);
		IGiKbTSecGrpInc[] retset = new IGiKbTSecGrpInc[retlist.size()];
		int idx = 0;
		for (GiKbJpaTSecGrpInc cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived TSecGrpInc record instance identified by the unique key UIncludeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	TSecGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	IncludeGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbTSecGrpInc readDerivedByUIncludeIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId,
		int argIncludeGroupId )
	{
		final String S_ProcName = "readDerivedByUIncludeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbTSecGrpInc retval = schema.getJpaHooksSchema().getTSecGrpIncService().findByUIncludeIdx(argTenantId,
		argTSecGroupId,
		argIncludeGroupId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readtsecgrpinc")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read the specific TSecGrpInc record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the TSecGrpInc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGrpInc readRec( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncPKey PKey )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec");
	}

	/**
	 *	Read the specific TSecGrpInc record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the TSecGrpInc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGrpInc readRec( IGiKbAuthorization Authorization,
		long argTenantId,
		long argTSecGrpIncId )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec-args");
	}

	/**
	 *	Lock the specific TSecGrpInc record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the TSecGrpInc instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGrpInc lockRec( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncPKey PKey )
	{
		final String S_ProcName = "lockRec";
		boolean permissionGranted = canUpdateTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatetsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "lockRec");
	}

	/**
	 *	Read all the specific TSecGrpInc record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific TSecGrpInc instances in the database accessible for the Authorization.
	 */
	@Override
	public IGiKbTSecGrpInc[] readAllRec( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllRec";
		boolean permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readAllRec");
	}


	/**
	 *	Read the specific TSecGrpInc record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	TSecGrpIncId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGrpInc readRecByIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argTSecGrpIncId )
	{
		final String S_ProcName = "readRecByIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByIdIdx");
	}

	/**
	 *	Read an array of the specific TSecGrpInc record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGrpInc[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readRecByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByTenantIdx");
	}

	/**
	 *	Read an array of the specific TSecGrpInc record instances identified by the duplicate key GroupIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	TSecGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGrpInc[] readRecByGroupIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId )
	{
		final String S_ProcName = "readRecByGroupIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGroupIdx");
	}

	/**
	 *	Read an array of the specific TSecGrpInc record instances identified by the duplicate key IncludeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	IncludeGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGrpInc[] readRecByIncludeIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argIncludeGroupId )
	{
		final String S_ProcName = "readRecByIncludeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByIncludeIdx");
	}

	/**
	 *	Read the specific TSecGrpInc record instance identified by the unique key UIncludeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	TSecGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@param	IncludeGroupId	The TSecGrpInc key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGrpInc readRecByUIncludeIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId,
		int argIncludeGroupId )
	{
		final String S_ProcName = "readRecByUIncludeIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGrpInc(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgrpinc", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGrpIncTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByUIncludeIdx");
	}
}
