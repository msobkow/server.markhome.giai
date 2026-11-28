
// Description: Java 25 DbIO implementation for GelReference.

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
 *	GiKbJpaGelReferenceTable database implementation for GelReference
 */
public class GiKbJpaGelReferenceTable implements IGiKbGelReferenceTable
{
	protected GiKbJpaSchema schema;


	public GiKbJpaGelReferenceTable(IGiKbSchema schema) {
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

	protected boolean canCreateGelReference(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "creategelreference");
		}
		return( permissionGranted );
	}

	protected boolean canReadGelReference(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "readgelreference");
		}
		return( permissionGranted );
	}

	protected boolean canUpdateGelReference(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "updategelreference");
		}
		return( permissionGranted );
	}

	protected boolean canDeleteGelReference(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "deletegelreference");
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
	public IGiKbGelReference createGelReference( IGiKbAuthorization Authorization,
		IGiKbGelReference rec )
	{
		final String S_ProcName = "createGelReference";
		boolean permissionGranted = canCreateGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "creategelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "createGelReference", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGelReference) {
			GiKbJpaGelReference jparec = (GiKbJpaGelReference)rec;
			GiKbJpaGelReference retval = schema.getJpaHooksSchema().getGelReferenceService().create(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "createGelReference", "rec", rec, "GiKbJpaGelReference");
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
	public IGiKbGelReference updateGelReference( IGiKbAuthorization Authorization,
		IGiKbGelReference rec )
	{
		final String S_ProcName = "updateGelReference";
		boolean permissionGranted = canUpdateGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "updateGelReference", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGelReference) {
			GiKbJpaGelReference jparec = (GiKbJpaGelReference)rec;
			GiKbJpaGelReference retval = schema.getJpaHooksSchema().getGelReferenceService().update(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "updateGelReference", "rec", rec, "GiKbJpaGelReference");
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
	public void deleteGelReference( IGiKbAuthorization Authorization,
		IGiKbGelReference rec )
	{
		final String S_ProcName = "deleteGelReference";
		boolean permissionGranted = canDeleteGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			return;
		}
		if (rec instanceof GiKbJpaGelReference) {
			GiKbJpaGelReference jparec = (GiKbJpaGelReference)rec;
			schema.getJpaHooksSchema().getGelReferenceService().deleteByPIdx(jparec.getPKey());
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "deleteGelReference", "rec", rec, "GiKbJpaGelReference");
		}

		throw new CFNotImplementedYetException(getClass(), "deleteGelReference");
	}

	/**
	 *	Delete the GelReference instances identified by the key RemainderIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RemainderTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelReferenceByRemainderIdx( IGiKbAuthorization Authorization,
		Long argRemainderTenantId,
		long argRemainderGelCacheId,
		Long argRemainderInstId )
	{
		final String S_ProcName = "deleteGelReferenceByRemainderIdx";
		boolean permissionGranted = canDeleteGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelReferenceService().deleteByRemainderIdx(argRemainderTenantId,
		argRemainderGelCacheId,
		argRemainderInstId);
	}


	/**
	 *	Delete the GelReference instances identified by the key RemainderIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelReferenceByRemainderIdx( IGiKbAuthorization Authorization,
		IGiKbGelReferenceByRemainderIdxKey argKey )
	{
		final String S_ProcName = "deleteGelReferenceByRemainderIdx";
		boolean permissionGranted = canDeleteGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelReferenceService().deleteByRemainderIdx(argKey.getOptionalRemainderTenantId(),
			argKey.getRequiredRemainderGelCacheId(),
			argKey.getOptionalRemainderInstId());
	}

	/**
	 *	Delete the GelReference instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelReferenceByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "deleteGelReferenceByPIdx";
		boolean permissionGranted = canDeleteGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelReferenceService().deleteByPIdx(argTenantId,
		argGelCacheId,
		argGelInstId);
	}

	/**
	 *	Delete the GelReference instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	@Override
	public void deleteGelReferenceByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey argKey )
	{
		final String S_ProcName = "deleteGelReferenceByPIdx";
		boolean permissionGranted = canDeleteGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelReferenceService().deleteByPIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredGelCacheId(),
			argKey.getRequiredGelInstId());
	}

	/**
	 *	Delete the GelReference instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelReferenceByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "deleteGelReferenceByTenantIdx";
		boolean permissionGranted = canDeleteGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelReferenceService().deleteByTenantIdx(argTenantId);
	}


	/**
	 *	Delete the GelReference instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelReferenceByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGelReferenceByTenantIdx";
		boolean permissionGranted = canDeleteGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelReferenceService().deleteByTenantIdx(argKey.getRequiredTenantId());
	}

	/**
	 *	Delete the GelReference instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelReferenceByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "deleteGelReferenceByGelCacheIdx";
		boolean permissionGranted = canDeleteGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelReferenceService().deleteByGelCacheIdx(argTenantId,
		argGelCacheId);
	}


	/**
	 *	Delete the GelReference instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelReferenceByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		final String S_ProcName = "deleteGelReferenceByGelCacheIdx";
		boolean permissionGranted = canDeleteGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelReferenceService().deleteByGelCacheIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredGelCacheId());
	}

	/**
	 *	Delete the GelReference instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelReference key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelReferenceByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "deleteGelReferenceByChainIdx";
		boolean permissionGranted = canDeleteGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelReferenceService().deleteByChainIdx(argChainInstTenantId,
		argChainInstGelCacheId,
		argChainInstGelInstId);
	}


	/**
	 *	Delete the GelReference instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelReferenceByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		final String S_ProcName = "deleteGelReferenceByChainIdx";
		boolean permissionGranted = canDeleteGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelReferenceService().deleteByChainIdx(argKey.getOptionalChainInstTenantId(),
			argKey.getOptionalChainInstGelCacheId(),
			argKey.getOptionalChainInstGelInstId());
	}


	/**
	 *	Read the derived GelReference record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelReference instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelReference readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelReference retval = schema.getJpaHooksSchema().getGelReferenceService().find(PKey);
		return(retval);
	}

	/**
	 *	Read the derived GelReference record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelReference readDerived( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelReference retval = schema.getJpaHooksSchema().getGelReferenceService().find(argTenantId,
		argGelCacheId,
		argGelInstId);
		return(retval);
	}

	/**
	 *	Lock the derived GelReference record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelReference instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelReference lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockDerived";
		boolean permissionGranted = canUpdateGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelReference retval = schema.getJpaHooksSchema().getGelReferenceService().lockByPIdx(PKey);
		return(retval);
	}

	/**
	 *	Read all GelReference instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelReference[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllDerived";
		boolean permissionGranted = canReadGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		List<GiKbJpaGelReference> retlist = schema.getJpaHooksSchema().getGelReferenceService().findAll();
		IGiKbGelReference[] retset = new IGiKbGelReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived GelReference record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelReference readDerivedByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readDerivedByPIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbGelReference retval = schema.getJpaHooksSchema().getGelReferenceService().find(argTenantId,
		argGelCacheId,
		argGelInstId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readgelreference")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived GelReference record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelReference[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readDerivedByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelReference> retlist = schema.getJpaHooksSchema().getGelReferenceService().findByTenantIdx(argTenantId);
		IGiKbGelReference[] retset = new IGiKbGelReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GelReference record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelReference[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "readDerivedByGelCacheIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelReference> retlist = schema.getJpaHooksSchema().getGelReferenceService().findByGelCacheIdx(argTenantId,
		argGelCacheId);
		IGiKbGelReference[] retset = new IGiKbGelReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GelReference record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelReference[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "readDerivedByChainIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelReference> retlist = schema.getJpaHooksSchema().getGelReferenceService().findByChainIdx(argChainInstTenantId,
		argChainInstGelCacheId,
		argChainInstGelInstId);
		IGiKbGelReference[] retset = new IGiKbGelReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GelReference record instances identified by the duplicate key RemainderIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RemainderTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelReference[] readDerivedByRemainderIdx( IGiKbAuthorization Authorization,
		Long argRemainderTenantId,
		long argRemainderGelCacheId,
		Long argRemainderInstId )
	{
		final String S_ProcName = "readDerivedByRemainderIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelReference> retlist = schema.getJpaHooksSchema().getGelReferenceService().findByRemainderIdx(argRemainderTenantId,
		argRemainderGelCacheId,
		argRemainderInstId);
		IGiKbGelReference[] retset = new IGiKbGelReference[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelReference cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the specific GelReference record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelReference instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelReference readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec");
	}

	/**
	 *	Read the specific GelReference record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelReference instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelReference readRec( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec-args");
	}

	/**
	 *	Lock the specific GelReference record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelReference instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelReference lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		boolean permissionGranted = canUpdateGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "lockRec");
	}

	/**
	 *	Read all the specific GelReference record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelReference instances in the database accessible for the Authorization.
	 */
	@Override
	public IGiKbGelReference[] readAllRec( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllRec";
		boolean permissionGranted = canReadGelReference(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readAllRec");
	}


	/**
	 *	Read the specific GelReference record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelReference readRecByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readRecByPIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByPIdx");
	}

	/**
	 *	Read an array of the specific GelReference record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelReference[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readRecByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByTenantIdx");
	}

	/**
	 *	Read an array of the specific GelReference record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelReference[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "readRecByGelCacheIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGelCacheIdx");
	}

	/**
	 *	Read an array of the specific GelReference record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelReference[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "readRecByChainIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByChainIdx");
	}

	/**
	 *	Read an array of the specific GelReference record instances identified by the duplicate key RemainderIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	RemainderTenantId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderGelCacheId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@param	RemainderInstId	The GelReference key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelReference[] readRecByRemainderIdx( IGiKbAuthorization Authorization,
		Long argRemainderTenantId,
		long argRemainderGelCacheId,
		Long argRemainderInstId )
	{
		final String S_ProcName = "readRecByRemainderIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelReference(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelreference", IGiKbSchema.SCHEMA_NAME, IGiKbGelReferenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByRemainderIdx");
	}
}
