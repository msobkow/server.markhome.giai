
// Description: Java 25 DbIO implementation for GelSequence.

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
 *	GiKbJpaGelSequenceTable database implementation for GelSequence
 */
public class GiKbJpaGelSequenceTable implements IGiKbGelSequenceTable
{
	protected GiKbJpaSchema schema;


	public GiKbJpaGelSequenceTable(IGiKbSchema schema) {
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

	protected boolean canCreateGelSequence(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "creategelsequence");
		}
		return( permissionGranted );
	}

	protected boolean canReadGelSequence(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), Authorization.getSecClusterId(), Authorization.getSecTenantId(), "readgelsequence");
		}
		return( permissionGranted );
	}

	protected boolean canUpdateGelSequence(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "updategelsequence");
		}
		return( permissionGranted );
	}

	protected boolean canDeleteGelSequence(String S_ProcName, IGiKbAuthorization Authorization) {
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
			permissionGranted = IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), IGiKbSchema.getSysClusterId(), IGiKbSchema.getSysTenantId(), "deletegelsequence");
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
	public IGiKbGelSequence createGelSequence( IGiKbAuthorization Authorization,
		IGiKbGelSequence rec )
	{
		final String S_ProcName = "createGelSequence";
		boolean permissionGranted = canCreateGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "creategelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "createGelSequence", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGelSequence) {
			GiKbJpaGelSequence jparec = (GiKbJpaGelSequence)rec;
			GiKbJpaGelSequence retval = schema.getJpaHooksSchema().getGelSequenceService().create(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "createGelSequence", "rec", rec, "GiKbJpaGelSequence");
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
	public IGiKbGelSequence updateGelSequence( IGiKbAuthorization Authorization,
		IGiKbGelSequence rec )
	{
		final String S_ProcName = "updateGelSequence";
		boolean permissionGranted = canUpdateGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			throw new CFNullArgumentException(getClass(), "updateGelSequence", 1, "rec");
		}
		else if (rec instanceof GiKbJpaGelSequence) {
			GiKbJpaGelSequence jparec = (GiKbJpaGelSequence)rec;
			GiKbJpaGelSequence retval = schema.getJpaHooksSchema().getGelSequenceService().update(jparec);
		return(retval);
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "updateGelSequence", "rec", rec, "GiKbJpaGelSequence");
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
	public void deleteGelSequence( IGiKbAuthorization Authorization,
		IGiKbGelSequence rec )
	{
		final String S_ProcName = "deleteGelSequence";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		if (rec == null) {
			return;
		}
		if (rec instanceof GiKbJpaGelSequence) {
			GiKbJpaGelSequence jparec = (GiKbJpaGelSequence)rec;
			schema.getJpaHooksSchema().getGelSequenceService().deleteByPIdx(jparec.getPKey());
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "deleteGelSequence", "rec", rec, "GiKbJpaGelSequence");
		}

		throw new CFNotImplementedYetException(getClass(), "deleteGelSequence");
	}

	/**
	 *	Delete the GelSequence instances identified by the key FirstInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	FirstInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelSequence key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelSequenceByFirstInstIdx( IGiKbAuthorization Authorization,
		Long argFirstInstTenantId,
		Long argFirstInstGelCacheId,
		Long argFirstInstId )
	{
		final String S_ProcName = "deleteGelSequenceByFirstInstIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByFirstInstIdx(argFirstInstTenantId,
		argFirstInstGelCacheId,
		argFirstInstId);
	}


	/**
	 *	Delete the GelSequence instances identified by the key FirstInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelSequenceByFirstInstIdx( IGiKbAuthorization Authorization,
		IGiKbGelSequenceByFirstInstIdxKey argKey )
	{
		final String S_ProcName = "deleteGelSequenceByFirstInstIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByFirstInstIdx(argKey.getOptionalFirstInstTenantId(),
			argKey.getOptionalFirstInstGelCacheId(),
			argKey.getOptionalFirstInstId());
	}

	/**
	 *	Delete the GelSequence instances identified by the key LastInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	LastInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelSequence key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelSequenceByLastInstIdx( IGiKbAuthorization Authorization,
		Long argLastInstTenantId,
		Long argLastInstGelCacheId,
		Long argLastInstId )
	{
		final String S_ProcName = "deleteGelSequenceByLastInstIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByLastInstIdx(argLastInstTenantId,
		argLastInstGelCacheId,
		argLastInstId);
	}


	/**
	 *	Delete the GelSequence instances identified by the key LastInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelSequenceByLastInstIdx( IGiKbAuthorization Authorization,
		IGiKbGelSequenceByLastInstIdxKey argKey )
	{
		final String S_ProcName = "deleteGelSequenceByLastInstIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByLastInstIdx(argKey.getOptionalLastInstTenantId(),
			argKey.getOptionalLastInstGelCacheId(),
			argKey.getOptionalLastInstId());
	}

	/**
	 *	Delete the GelSequence instance identified by the primary key attributes.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSequence key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelSequenceByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "deleteGelSequenceByPIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByPIdx(argTenantId,
		argGelCacheId,
		argGelInstId);
	}

	/**
	 *	Delete the GelSequence instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The primary key identifying the instance to be deleted.
	 */
	@Override
	public void deleteGelSequenceByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey argKey )
	{
		final String S_ProcName = "deleteGelSequenceByPIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByPIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredGelCacheId(),
			argKey.getRequiredGelInstId());
	}

	/**
	 *	Delete the GelSequence instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelSequenceByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "deleteGelSequenceByTenantIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByTenantIdx(argTenantId);
	}


	/**
	 *	Delete the GelSequence instances identified by the key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelSequenceByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGelSequenceByTenantIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByTenantIdx(argKey.getRequiredTenantId());
	}

	/**
	 *	Delete the GelSequence instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelSequenceByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "deleteGelSequenceByGelCacheIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByGelCacheIdx(argTenantId,
		argGelCacheId);
	}


	/**
	 *	Delete the GelSequence instances identified by the key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelSequenceByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		final String S_ProcName = "deleteGelSequenceByGelCacheIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByGelCacheIdx(argKey.getRequiredTenantId(),
			argKey.getRequiredGelCacheId());
	}

	/**
	 *	Delete the GelSequence instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSequence key attribute of the instance generating the id.
	 */
	@Override
	public void deleteGelSequenceByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "deleteGelSequenceByChainIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByChainIdx(argChainInstTenantId,
		argChainInstGelCacheId,
		argChainInstGelInstId);
	}


	/**
	 *	Delete the GelSequence instances identified by the key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argKey	The key identifying the instances to be deleted.
	 */
	@Override
	public void deleteGelSequenceByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		final String S_ProcName = "deleteGelSequenceByChainIdx";
		boolean permissionGranted = canDeleteGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "deletegelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		schema.getJpaHooksSchema().getGelSequenceService().deleteByChainIdx(argKey.getOptionalChainInstTenantId(),
			argKey.getOptionalChainInstGelCacheId(),
			argKey.getOptionalChainInstGelInstId());
	}


	/**
	 *	Read the derived GelSequence record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSequence instance to be read.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelSequence readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelSequence retval = schema.getJpaHooksSchema().getGelSequenceService().find(PKey);
		return(retval);
	}

	/**
	 *	Read the derived GelSequence record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelSequence readDerived( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readDerived";
		boolean permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelSequence retval = schema.getJpaHooksSchema().getGelSequenceService().find(argTenantId,
		argGelCacheId,
		argGelInstId);
		return(retval);
	}

	/**
	 *	Lock the derived GelSequence record instance by primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSequence instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelSequence lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockDerived";
		boolean permissionGranted = canUpdateGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		IGiKbGelSequence retval = schema.getJpaHooksSchema().getGelSequenceService().lockByPIdx(PKey);
		return(retval);
	}

	/**
	 *	Read all GelSequence instances.
	 *
	 *	@param	Authorization	The session authorization information.	
	 *
	 *	@return An array of derived record instances, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelSequence[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllDerived";
		boolean permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		List<GiKbJpaGelSequence> retlist = schema.getJpaHooksSchema().getGelSequenceService().findAll();
		IGiKbGelSequence[] retset = new IGiKbGelSequence[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelSequence cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the derived GelSequence record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 */
	@Override
	public IGiKbGelSequence readDerivedByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readDerivedByPIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		IGiKbGelSequence retval = schema.getJpaHooksSchema().getGelSequenceService().find(argTenantId,
		argGelCacheId,
		argGelInstId);
		if(retval != null && !IGiKbSchema.getSystemId().equals(Authorization.getSecUserId())) {
				IGiKbTenant tenant = retval.getRequiredOwnerTenant();
				IGiKbCluster cluster = tenant.getRequiredContainerCluster();
			CFDbKeyHash256 effClusterId = cluster.getRequiredId();
			CFDbKeyHash256 effTenantId = tenant.getRequiredId();
			if (!IGiKbSchema.getSecurityService().isMemberOfTenantGroup(Authorization.getSecUserId(), effClusterId, effTenantId, "readgelsequence")) {
				retval = null;
			}
		}
		return(retval);
	}

	/**
	 *	Read an array of the derived GelSequence record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelSequence[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readDerivedByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelSequence> retlist = schema.getJpaHooksSchema().getGelSequenceService().findByTenantIdx(argTenantId);
		IGiKbGelSequence[] retset = new IGiKbGelSequence[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelSequence cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GelSequence record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelSequence[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "readDerivedByGelCacheIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelSequence> retlist = schema.getJpaHooksSchema().getGelSequenceService().findByGelCacheIdx(argTenantId,
		argGelCacheId);
		IGiKbGelSequence[] retset = new IGiKbGelSequence[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelSequence cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GelSequence record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelSequence[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "readDerivedByChainIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelSequence> retlist = schema.getJpaHooksSchema().getGelSequenceService().findByChainIdx(argChainInstTenantId,
		argChainInstGelCacheId,
		argChainInstGelInstId);
		IGiKbGelSequence[] retset = new IGiKbGelSequence[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelSequence cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GelSequence record instances identified by the duplicate key FirstInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	FirstInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelSequence[] readDerivedByFirstInstIdx( IGiKbAuthorization Authorization,
		Long argFirstInstTenantId,
		Long argFirstInstGelCacheId,
		Long argFirstInstId )
	{
		final String S_ProcName = "readDerivedByFirstInstIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelSequence> retlist = schema.getJpaHooksSchema().getGelSequenceService().findByFirstInstIdx(argFirstInstTenantId,
		argFirstInstGelCacheId,
		argFirstInstId);
		IGiKbGelSequence[] retset = new IGiKbGelSequence[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelSequence cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read an array of the derived GelSequence record instances identified by the duplicate key LastInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	LastInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return An array of derived instances for the specified key, potentially with 0 elements in the set.
	 */
	@Override
	public IGiKbGelSequence[] readDerivedByLastInstIdx( IGiKbAuthorization Authorization,
		Long argLastInstTenantId,
		Long argLastInstGelCacheId,
		Long argLastInstId )
	{
		final String S_ProcName = "readDerivedByLastInstIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		List<GiKbJpaGelSequence> retlist = schema.getJpaHooksSchema().getGelSequenceService().findByLastInstIdx(argLastInstTenantId,
		argLastInstGelCacheId,
		argLastInstId);
		IGiKbGelSequence[] retset = new IGiKbGelSequence[retlist.size()];
		int idx = 0;
		for (GiKbJpaGelSequence cur: retlist) {
			retset[idx++] = cur;
		}
		return( retset );
	}

	/**
	 *	Read the specific GelSequence record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSequence instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelSequence readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec");
	}

	/**
	 *	Read the specific GelSequence record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSequence instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelSequence readRec( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readRec";
		boolean permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readRec-args");
	}

	/**
	 *	Lock the specific GelSequence record instance identified by the primary key.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	PKey	The primary key of the GelSequence instance to be locked.
	 *
	 *	@return The record instance for the specified primary key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelSequence lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		boolean permissionGranted = canUpdateGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "updategelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "lockRec");
	}

	/**
	 *	Read all the specific GelSequence record instances.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@return All the specific GelSequence instances in the database accessible for the Authorization.
	 */
	@Override
	public IGiKbGelSequence[] readAllRec( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "readAllRec";
		boolean permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}

		throw new CFNotImplementedYetException(getClass(), "readAllRec");
	}


	/**
	 *	Read the specific GelSequence record instance identified by the unique key PIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return The record instance for the specified key, or null if there is
	 *		no such existing key value.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelSequence readRecByPIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		final String S_ProcName = "readRecByPIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByPIdx");
	}

	/**
	 *	Read an array of the specific GelSequence record instances identified by the duplicate key TenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelSequence[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		final String S_ProcName = "readRecByTenantIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByTenantIdx");
	}

	/**
	 *	Read an array of the specific GelSequence record instances identified by the duplicate key GelCacheIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	TenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	GelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelSequence[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		final String S_ProcName = "readRecByGelCacheIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByGelCacheIdx");
	}

	/**
	 *	Read an array of the specific GelSequence record instances identified by the duplicate key ChainIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	ChainInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	ChainInstGelInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelSequence[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		final String S_ProcName = "readRecByChainIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByChainIdx");
	}

	/**
	 *	Read an array of the specific GelSequence record instances identified by the duplicate key FirstInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	FirstInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	FirstInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelSequence[] readRecByFirstInstIdx( IGiKbAuthorization Authorization,
		Long argFirstInstTenantId,
		Long argFirstInstGelCacheId,
		Long argFirstInstId )
	{
		final String S_ProcName = "readRecByFirstInstIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByFirstInstIdx");
	}

	/**
	 *	Read an array of the specific GelSequence record instances identified by the duplicate key LastInstIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	LastInstTenantId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstGelCacheId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@param	LastInstId	The GelSequence key attribute of the instance generating the id.
	 *
	 *	@return An array of derived record instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFNotSupportedException thrown by client-side implementations.
	 */
	@Override
	public IGiKbGelSequence[] readRecByLastInstIdx( IGiKbAuthorization Authorization,
		Long argLastInstTenantId,
		Long argLastInstGelCacheId,
		Long argLastInstId )
	{
		final String S_ProcName = "readRecByLastInstIdx";
		boolean permissionGranted = false;
		if (!permissionGranted) {
			permissionGranted = canReadGelSequence(S_ProcName, Authorization);
		}
		if (!permissionGranted) {
			throw new CFPermissionDeniedException(getClass(), S_ProcName, "readgelsequence", IGiKbSchema.SCHEMA_NAME, IGiKbGelSequenceTable.TABLE_NAME, Authorization.getAuthUuid6().toString());//"Permission '%4$s' denied attempting to access %1$s.%2$s for user id %3$s"
		}
		throw new CFNotImplementedYetException(getClass(), "readRecByLastInstIdx");
	}
}
