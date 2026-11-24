
// Description: Java 25 DbIO implementation for TSecGroup.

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
 *	GiKbJpaTSecGroupTable database implementation for TSecGroup
 */
public class GiKbJpaTSecGroupTable implements IGiKbTSecGroupTable
{
	protected GiKbJpaSchema schema;


	public GiKbJpaTSecGroupTable(IGiKbSchema schema) {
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

	protected boolean canCreateTSecGroup(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "createtsecgroup");
		}
		return( permissionGranted );
	}

	protected boolean canReadTSecGroup(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "readtsecgroup");
		}
		return( permissionGranted );
	}

	protected boolean canUpdateTSecGroup(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "updatetsecgroup");
		}
		return( permissionGranted );
	}

	protected boolean canDeleteTSecGroup(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "deletetsecgroup");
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
	public IGiKbTSecGroup createTSecGroup( IGiKbAuthorization Authorization,
		IGiKbTSecGroup rec )
	{
		final String S_ProcName = "createTSecGroup";
		boolean permissionGranted = canCreateTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "createtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "createTSecGroup", 1, "rec");
		}
		else if (rec instanceof GiKbJpaTSecGroup) {
			GiKbJpaTSecGroup jparec = (GiKbJpaTSecGroup)rec;
			jparec.setCreatedAt(LocalDateTime.now());
			jparec.setUpdatedAt(jparec.getCreatedAt());
			jparec.setCreatedByUserId(Authorization.getSecUserId());
			jparec.setUpdatedByUserId(Authorization.getSecUserId());
			GiKbJpaTSecGroup retval = schema.getJpaHooksSchema().getTSecGroupService().create(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "createTSecGroup", "rec", rec, "GiKbJpaTSecGroup");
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
	public IGiKbTSecGroup updateTSecGroup( IGiKbAuthorization Authorization,
		IGiKbTSecGroup rec )
	{
		final String S_ProcName = "updateTSecGroup";
		boolean permissionGranted = canUpdateTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "updateTSecGroup", 1, "rec");
		}
		else if (rec instanceof GiKbJpaTSecGroup) {
			GiKbJpaTSecGroup jparec = (GiKbJpaTSecGroup)rec;
			jparec.setUpdatedAt(LocalDateTime.now());
			jparec.setUpdatedByUserId(Authorization.getSecUserId());
			GiKbJpaTSecGroup retval = schema.getJpaHooksSchema().getTSecGroupService().update(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "updateTSecGroup", "rec", rec, "GiKbJpaTSecGroup");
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
	public void deleteTSecGroup( IGiKbAuthorization Authorization,
		IGiKbTSecGroup rec )
	{
		final String S_ProcName = "deleteTSecGroup";
		boolean permissionGranted = canDeleteTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			return;
		}
		if (rec instanceof GiKbJpaTSecGroup) {
			GiKbJpaTSecGroup jparec = (GiKbJpaTSecGroup)rec;
			schema.getJpaHooksSchema().getTSecGroupService().deleteByIdIdx(jparec.getPKey());
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "deleteTSecGroup", "rec", rec, "GiKbJpaTSecGroup");
		}

		throw new CFNotImplementedYetException(getClass(), "deleteTSecGroup");
	}

	/**
	 *	Delete the TSecGroup instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@param	TSecGroupId	The TSecGroup key attribute of the instance generating the id.
	 */
	@Override
	public void deleteTSecGroupByIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId )
	{
		final String S_ProcName = "deleteTSecGroupByIdIdx";
		boolean permissionGranted = canDeleteTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGroupService().deleteByIdIdx(argTenantId,
		argTSecGroupId);
	}

	/**
	 *	Delete the TSecGroup instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	@Override
	public void deleteTSecGroupByIdIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGroupPKey argKey )
	{
		final String S_ProcName = "deleteTSecGroupByIdIdx";
		boolean permissionGranted = canDeleteTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGroupService().deleteByIdIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredTSecGroupId());
	}

	/**
	 *	Delete the TSecGroup instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 */
	@Override
	public void deleteTSecGroupByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "deleteTSecGroupByTenantIdx";
		boolean permissionGranted = canDeleteTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGroupService().deleteByTenantIdx(argTenantId);
	}


	/**
	 *	Delete the TSecGroup instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteTSecGroupByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGroupByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteTSecGroupByTenantIdx";
		boolean permissionGranted = canDeleteTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGroupService().deleteByTenantIdx(argKey.getRequiredTenantId());
	}

	/**
	 *	Delete the TSecGroup instances identified by the key TenantVisIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@param	IsVisible	The TSecGroup key attribute of the instance generating the id.
	 */
	@Override
	public void deleteTSecGroupByTenantVisIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		boolean argIsVisible )
	{
		final String S_ProcName = "deleteTSecGroupByTenantVisIdx";
		boolean permissionGranted = canDeleteTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGroupService().deleteByTenantVisIdx(argTenantId,
		argIsVisible);
	}


	/**
	 *	Delete the TSecGroup instances identified by the key TenantVisIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteTSecGroupByTenantVisIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGroupByTenantVisIdxKey argKey )
	{
		final String S_ProcName = "deleteTSecGroupByTenantVisIdx";
		boolean permissionGranted = canDeleteTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGroupService().deleteByTenantVisIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredIsVisible());
	}

	/**
	 *	Delete the TSecGroup instances identified by the key UNameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TSecGroup key attribute of the instance generating the id.
	 */
	@Override
	public void deleteTSecGroupByUNameIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		String argName )
	{
		final String S_ProcName = "deleteTSecGroupByUNameIdx";
		boolean permissionGranted = canDeleteTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGroupService().deleteByUNameIdx(argTenantId,
		argName);
	}


	/**
	 *	Delete the TSecGroup instances identified by the key UNameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteTSecGroupByUNameIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGroupByUNameIdxKey argKey )
	{
		final String S_ProcName = "deleteTSecGroupByUNameIdx";
		boolean permissionGranted = canDeleteTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getTSecGroupService().deleteByUNameIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredName());
	}


	/**
	 *	Read the derived TSecGroup record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the TSecGroup instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbTSecGroup readDerived( IGiKbAuthorization Authorization,
		IGiKbTSecGroupPKey PKey )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbTSecGroup retval = schema.getJpaHooksSchema().getTSecGroupService().find(PKey);
		return(retval);
	}

	/**
	 *	Read the derived TSecGroup record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbTSecGroup readDerived( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbTSecGroup retval = schema.getJpaHooksSchema().getTSecGroupService().find(argTenantId,
		argTSecGroupId);
		return(retval);
	}

	/**
	 *	Lock the derived TSecGroup record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the TSecGroup instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbTSecGroup lockDerived( IGiKbAuthorization Authorization,
		IGiKbTSecGroupPKey PKey )
	{
		final String S_ProcName = "lockDerived";
		boolean permissionGranted = canUpdateTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbTSecGroup retval = schema.getJpaHooksSchema().getTSecGroupService().lockByIdIdx(PKey);
		return(retval);
	}

	/**
	 *	Read all TSecGroup instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbTSecGroup[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllDerived";
		boolean permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		List<GiKbJpaTSecGroup> retlist = schema.getJpaHooksSchema().getTSecGroupService().findAll();
		IGiKbTSecGroup[] retset = new IGiKbTSecGroup[retlist.size()];
		int idx = 0;
		for (GiKbJpaTSecGroup cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived TSecGroup record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@param	TSecGroupId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbTSecGroup readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId )
	{
		final String S_ProcName = "readDerivedByIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbTSecGroup retval = schema.getJpaHooksSchema().getTSecGroupService().find(argTenantId,
		argTSecGroupId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredContainerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readtsecgroup")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived TSecGroup record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbTSecGroup[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readDerivedByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaTSecGroup> retlist = schema.getJpaHooksSchema().getTSecGroupService().findByTenantIdx(argTenantId);
		IGiKbTSecGroup[] retset = new IGiKbTSecGroup[retlist.size()];
		int idx = 0;
		for (GiKbJpaTSecGroup cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived TSecGroup record instances identified by the duplicate key TenantVisIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@param	IsVisible	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbTSecGroup[] readDerivedByTenantVisIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		boolean argIsVisible )
	{
		final String S_ProcName = "readDerivedByTenantVisIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaTSecGroup> retlist = schema.getJpaHooksSchema().getTSecGroupService().findByTenantVisIdx(argTenantId,
		argIsVisible);
		IGiKbTSecGroup[] retset = new IGiKbTSecGroup[retlist.size()];
		int idx = 0;
		for (GiKbJpaTSecGroup cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived TSecGroup record instance identified by the unique key UNameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbTSecGroup readDerivedByUNameIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		String argName )
	{
		final String S_ProcName = "readDerivedByUNameIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbTSecGroup retval = schema.getJpaHooksSchema().getTSecGroupService().findByUNameIdx(argTenantId,
		argName);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredContainerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readtsecgroup")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read the specific TSecGroup record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the TSecGroup instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGroup readRec( IGiKbAuthorization Authorization,
		IGiKbTSecGroupPKey PKey )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec");
	}

	/**
	 *	Read the specific TSecGroup record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the TSecGroup instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGroup readRec( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec-args");
	}

	/**
	 *	Lock the specific TSecGroup record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the TSecGroup instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGroup lockRec( IGiKbAuthorization Authorization,
		IGiKbTSecGroupPKey PKey )
	{
		final String S_ProcName = "lockRec";
		boolean permissionGranted = canUpdateTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatetsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "lockRec");
	}

	/**
	 *	Read all the specific TSecGroup record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific TSecGroup instances in the database accessible for the Authorization.
	 */
	@Override
	public IGiKbTSecGroup[] readAllRec( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllRec";
		boolean permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readAllRec");
	}


	/**
	 *	Read the specific TSecGroup record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@param	TSecGroupId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGroup readRecByIdIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId )
	{
		final String S_ProcName = "readRecByIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByIdIdx");
	}

	/**
	 *	Read an array of the specific TSecGroup record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGroup[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readRecByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByTenantIdx");
	}

	/**
	 *	Read an array of the specific TSecGroup record instances identified by the duplicate key TenantVisIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@param	IsVisible	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGroup[] readRecByTenantVisIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		boolean argIsVisible )
	{
		final String S_ProcName = "readRecByTenantVisIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByTenantVisIdx");
	}

	/**
	 *	Read the specific TSecGroup record instance identified by the unique key UNameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@param	Name	The TSecGroup key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbTSecGroup readRecByUNameIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		String argName )
	{
		final String S_ProcName = "readRecByUNameIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadTSecGroup(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readtsecgroup", IGiKbSchema.SCHEMA_NAME, IGiKbTSecGroupTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByUNameIdx");
	}
}
