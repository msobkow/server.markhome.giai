
// Description: Java 25 DbIO implementation for SecDevice.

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
 *	GiKbJpaSecDeviceTable database implementation for SecDevice
 */
public class GiKbJpaSecDeviceTable implements IGiKbSecDeviceTable
{
	protected GiKbJpaSchema schema;


	public GiKbJpaSecDeviceTable(IGiKbSchema schema) {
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

	protected boolean canCreateSecDevice(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfSystemGroup(Authorization.getSecUserId(), "createsecdevice");
		}
		return( permissionGranted );
	}

	protected boolean canReadSecDevice(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfSystemGroup(Authorization.getSecUserId(), "readsecdevice");
		}
		return( permissionGranted );
	}

	protected boolean canUpdateSecDevice(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfSystemGroup(Authorization.getSecUserId(), "updatesecdevice");
		}
		return( permissionGranted );
	}

	protected boolean canDeleteSecDevice(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfSystemGroup(Authorization.getSecUserId(), "deletesecdevice");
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
	public IGiKbSecDevice createSecDevice( IGiKbAuthorization Authorization,
		IGiKbSecDevice rec )
	{
		final String S_ProcName = "createSecDevice";
		boolean permissionGranted = canCreateSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "createsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "createSecDevice", 1, "rec");
		}
		else if (rec instanceof GiKbJpaSecDevice) {
			GiKbJpaSecDevice jparec = (GiKbJpaSecDevice)rec;
			jparec.setCreatedAt(LocalDateTime.now());
			jparec.setUpdatedAt(jparec.getCreatedAt());
			jparec.setCreatedByUserId(Authorization.getSecUserId());
			jparec.setUpdatedByUserId(Authorization.getSecUserId());
			GiKbJpaSecDevice retval = schema.getJpaHooksSchema().getSecDeviceService().create(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "createSecDevice", "rec", rec, "GiKbJpaSecDevice");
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
	public IGiKbSecDevice updateSecDevice( IGiKbAuthorization Authorization,
		IGiKbSecDevice rec )
	{
		final String S_ProcName = "updateSecDevice";
		boolean permissionGranted = canUpdateSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatesecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "updateSecDevice", 1, "rec");
		}
		else if (rec instanceof GiKbJpaSecDevice) {
			GiKbJpaSecDevice jparec = (GiKbJpaSecDevice)rec;
			jparec.setUpdatedAt(LocalDateTime.now());
			jparec.setUpdatedByUserId(Authorization.getSecUserId());
			GiKbJpaSecDevice retval = schema.getJpaHooksSchema().getSecDeviceService().update(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "updateSecDevice", "rec", rec, "GiKbJpaSecDevice");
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
	public void deleteSecDevice( IGiKbAuthorization Authorization,
		IGiKbSecDevice rec )
	{
		final String S_ProcName = "deleteSecDevice";
		boolean permissionGranted = canDeleteSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			return;
		}
		if (rec instanceof GiKbJpaSecDevice) {
			GiKbJpaSecDevice jparec = (GiKbJpaSecDevice)rec;
			schema.getJpaHooksSchema().getSecDeviceService().deleteByIdIdx(jparec.getPKey());
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "deleteSecDevice", "rec", rec, "GiKbJpaSecDevice");
		}

		throw new CFNotImplementedYetException(getClass(), "deleteSecDevice");
	}

	/**
	 *	Delete the SecDevice instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SecUserId	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@param	DevName	The SecDevice key attribute of the instance generating the id.
	 */
	@Override
	public void deleteSecDeviceByIdIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		String argDevName )
	{
		final String S_ProcName = "deleteSecDeviceByIdIdx";
		boolean permissionGranted = canDeleteSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecDeviceService().deleteByIdIdx(argSecUserId,
		argDevName);
	}

	/**
	 *	Delete the SecDevice instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	@Override
	public void deleteSecDeviceByIdIdx( IGiKbAuthorization Authorization,
		IGiKbSecDevicePKey argKey )
	{
		final String S_ProcName = "deleteSecDeviceByIdIdx";
		boolean permissionGranted = canDeleteSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecDeviceService().deleteByIdIdx(argKey.getRequiredSecUserId(),
			argKey.getRequiredDevName());
	}

	/**
	 *	Delete the SecDevice instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SecUserId	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@param	DevName	The SecDevice key attribute of the instance generating the id.
	 */
	@Override
	public void deleteSecDeviceByNameIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		String argDevName )
	{
		final String S_ProcName = "deleteSecDeviceByNameIdx";
		boolean permissionGranted = canDeleteSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecDeviceService().deleteByNameIdx(argSecUserId,
		argDevName);
	}


	/**
	 *	Delete the SecDevice instances identified by the key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteSecDeviceByNameIdx( IGiKbAuthorization Authorization,
		IGiKbSecDeviceByNameIdxKey argKey )
	{
		final String S_ProcName = "deleteSecDeviceByNameIdx";
		boolean permissionGranted = canDeleteSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecDeviceService().deleteByNameIdx(argKey.getRequiredSecUserId(),
			argKey.getRequiredDevName());
	}

	/**
	 *	Delete the SecDevice instances identified by the key UserIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SecUserId	The SecDevice key attribute of the instance generating the id.
	 */
	@Override
	public void deleteSecDeviceByUserIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId )
	{
		final String S_ProcName = "deleteSecDeviceByUserIdx";
		boolean permissionGranted = canDeleteSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecDeviceService().deleteByUserIdx(argSecUserId);
	}


	/**
	 *	Delete the SecDevice instances identified by the key UserIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteSecDeviceByUserIdx( IGiKbAuthorization Authorization,
		IGiKbSecDeviceByUserIdxKey argKey )
	{
		final String S_ProcName = "deleteSecDeviceByUserIdx";
		boolean permissionGranted = canDeleteSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletesecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getSecDeviceService().deleteByUserIdx(argKey.getRequiredSecUserId());
	}


	/**
	 *	Read the derived SecDevice record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecDevice instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbSecDevice readDerived( IGiKbAuthorization Authorization,
		IGiKbSecDevicePKey PKey )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbSecDevice retval = schema.getJpaHooksSchema().getSecDeviceService().find(PKey);
		return(retval);
	}

	/**
	 *	Read the derived SecDevice record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbSecDevice readDerived( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		String argDevName )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbSecDevice retval = schema.getJpaHooksSchema().getSecDeviceService().find(argSecUserId,
		argDevName);
		return(retval);
	}

	/**
	 *	Lock the derived SecDevice record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecDevice instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbSecDevice lockDerived( IGiKbAuthorization Authorization,
		IGiKbSecDevicePKey PKey )
	{
		final String S_ProcName = "lockDerived";
		boolean permissionGranted = canUpdateSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatesecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbSecDevice retval = schema.getJpaHooksSchema().getSecDeviceService().lockByIdIdx(PKey);
		return(retval);
	}

	/**
	 *	Read all SecDevice instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbSecDevice[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllDerived";
		boolean permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		List<GiKbJpaSecDevice> retlist = schema.getJpaHooksSchema().getSecDeviceService().findAll();
		IGiKbSecDevice[] retset = new IGiKbSecDevice[retlist.size()];
		int idx = 0;
		for (GiKbJpaSecDevice cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived SecDevice record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SecUserId	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@param	DevName	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbSecDevice readDerivedByIdIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		String argDevName )
	{
		final String S_ProcName = "readDerivedByIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbSecDevice retval = schema.getJpaHooksSchema().getSecDeviceService().find(argSecUserId,
		argDevName);
		return(retval);
	}

	/**
	 *	Read the derived SecDevice record instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SecUserId	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@param	DevName	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbSecDevice readDerivedByNameIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		String argDevName )
	{
		final String S_ProcName = "readDerivedByNameIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbSecDevice retval = schema.getJpaHooksSchema().getSecDeviceService().findByNameIdx(argSecUserId,
		argDevName);
		return(retval);
	}

	/**
	 *	Read an array of the derived SecDevice record instances identified by the duplicate key UserIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SecUserId	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbSecDevice[] readDerivedByUserIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId )
	{
		final String S_ProcName = "readDerivedByUserIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaSecDevice> retlist = schema.getJpaHooksSchema().getSecDeviceService().findByUserIdx(argSecUserId);
		IGiKbSecDevice[] retset = new IGiKbSecDevice[retlist.size()];
		int idx = 0;
		for (GiKbJpaSecDevice cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the specific SecDevice record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecDevice instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecDevice readRec( IGiKbAuthorization Authorization,
		IGiKbSecDevicePKey PKey )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec");
	}

	/**
	 *	Read the specific SecDevice record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecDevice instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecDevice readRec( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		String argDevName )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec-args");
	}

	/**
	 *	Lock the specific SecDevice record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the SecDevice instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecDevice lockRec( IGiKbAuthorization Authorization,
		IGiKbSecDevicePKey PKey )
	{
		final String S_ProcName = "lockRec";
		boolean permissionGranted = canUpdateSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updatesecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "lockRec");
	}

	/**
	 *	Read all the specific SecDevice record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific SecDevice instances in the database accessible for the Authorization.
	 */
	@Override
	public IGiKbSecDevice[] readAllRec( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllRec";
		boolean permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readAllRec");
	}


	/**
	 *	Read the specific SecDevice record instance identified by the unique key IdIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SecUserId	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@param	DevName	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecDevice readRecByIdIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		String argDevName )
	{
		final String S_ProcName = "readRecByIdIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByIdIdx");
	}

	/**
	 *	Read the specific SecDevice record instance identified by the unique key NameIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SecUserId	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@param	DevName	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecDevice readRecByNameIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		String argDevName )
	{
		final String S_ProcName = "readRecByNameIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByNameIdx");
	}

	/**
	 *	Read an array of the specific SecDevice record instances identified by the duplicate key UserIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	SecUserId	The SecDevice key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbSecDevice[] readRecByUserIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId )
	{
		final String S_ProcName = "readRecByUserIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadSecDevice(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readsecdevice", IGiKbSchema.SCHEMA_NAME, IGiKbSecDeviceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByUserIdx");
	}
}
