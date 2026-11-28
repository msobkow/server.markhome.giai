// Description: Java 17 implJustPubementation of a TSecGrpInc buffer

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

package server.markhome.giai.v1_1.gikb.gikb.buff;

import java.lang.reflect.*;
import java.io.*;
import java.math.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;

public class GiKbPubBuffTSecGrpInc
	implements IGiKbPubTSecGrpInc, Comparable<Object>, Serializable
{
	protected IGiKbPubTSecGrpIncPKey pkey = new GiKbPubBuffTSecGrpIncPKey();
	protected int requiredRevision;
	protected CFDbKeyHash256 createdByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_CREATED_BY);
	protected CFDbKeyHash256 createdBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);
	protected LocalDateTime createdAt = LocalDateTime.now();
	protected CFDbKeyHash256 updatedByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_UPDATED_BY);
	protected CFDbKeyHash256 updatedBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);
	protected LocalDateTime updatedAt = LocalDateTime.now();
	protected int requiredTSecGroupId;
	protected int requiredIncludeGroupId;

	public GiKbPubBuffTSecGrpInc() {
		pkey = new GiKbPubBuffTSecGrpIncPKey();
		requiredTSecGroupId = IGiKbPubTSecGrpInc.TSECGROUPID_INIT_VALUE;
		requiredIncludeGroupId = IGiKbPubTSecGrpInc.INCLUDEGROUPID_INIT_VALUE;
	}

	@Override
	public IGiKbPubTSecGrpIncPKey getPKey() {
		return(pkey);
	}

	@Override
	public void setPKey(IGiKbPubTSecGrpIncPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else {
			this.pkey = pkey;
		}
	}

	@Override
	public long getRequiredTenantId() {
		return(getPKey().getRequiredTenantId());
	}

	@Override
	public void setRequiredTenantId( long value ) {
		if( value < IGiKbPubTSecGrpInc.TENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredTenantId",
				1,
				"value",
				value,
				IGiKbPubTSecGrpInc.TENANTID_MIN_VALUE );
		}
		getPKey().setRequiredTenantId(value);
	}

	@Override
	public long getRequiredTSecGrpIncId() {
		return(getPKey().getRequiredTSecGrpIncId());
	}

	@Override
	public void setRequiredTSecGrpIncId( long value ) {
		if( value < IGiKbPubTSecGrpInc.TSECGRPINCID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredTSecGrpIncId",
				1,
				"value",
				value,
				IGiKbPubTSecGrpInc.TSECGRPINCID_MIN_VALUE );
		}
		getPKey().setRequiredTSecGrpIncId(value);
	}

	@Override
	public IGiKbPubTenant getRequiredOwnerTenant(long argTenantId) {
		IGiKbPubSchema targetBackingGiKb = IGiKbPubSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerTenant", 0, "IGiKbPubSchema.getBackingGiKb()");
		}
		IGiKbPubTenantTable targetTable = targetBackingGiKb.getTableTenant();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerTenant", 0, "IGiKbPubSchema.getBackingGiKb().getTableTenant()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId()));
	}

	@Override
	public void setRequiredOwnerTenant(long argTenantId) {
		IGiKbPubSchema targetBackingGiKb = IGiKbPubSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerTenant-args", 0, "IGiKbPubSchema.getBackingGiKb()");
		}
		IGiKbPubTenantTable targetTable = targetBackingGiKb.getTableTenant();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb().getTableTenant()");
		}
		IGiKbPubTenant found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId);
		if (found == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerTenant-args", 0, "found");
		}
		else if (found instanceof IGiKbPubTenant) || (found instanceof IGiKbPubTenant)) {
			super.setRequiredOwnerTenant(argTenantId);
		requiredTenantId = argTenantId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setRequiredOwnerTenant-args", "found", found, "IGiKbPubTenantIGiKbPubTenant");
		}
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbPubTenant argObj) {

		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerTenant", 1, "argObj");
		}
		else {
			setRequiredTenantId(argObj.getRequiredId());
		}
	}

	@Override
	public CFDbKeyHash256 getCreatedByUserId() {
		return( createdByUserId );
	}

	@Override
	public void setJustPubCreatedByUserId( CFDbKeyHash256 value ) {
		createdByUserId = value;
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( createdAt );
	}

	@Override
	public void setJustPubCreatedAt( LocalDateTime value ) {
		createdAt = value;
	}

	@Override
	public CFDbKeyHash256 getUpdatedByUserId() {
		return( updatedByUserId );
	}

	@Override
	public void setJustPubUpdatedByUserId( CFDbKeyHash256 value ) {
		updatedByUserId = value;
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( updatedAt );
	}

	@Override
	public void setJustPubUpdatedAt( LocalDateTime value ) {
		updatedAt = value;
	}

	@Override
	public int getRequiredRevision() {
		return( requiredRevision );
	}

	@Override
	public void setRequiredRevision( int value ) {
		requiredRevision = value;
	}

	@Override
	public int getClassCode() {
		return( IGiKbPubTSecGrpInc.CLASS_CODE );
	}

	@Override
	public IGiKbPubTSecGroup getRequiredContainerGroup(long argTenantId,
		int argTSecGroupId) {
		IGiKbPubSchema targetBackingGiKb = IGiKbPubSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerGroup", 0, "IGiKbPubSchema.getBackingGiKb()");
		}
		IGiKbPubTSecGroupTable targetTable = targetBackingGiKb.getTableTSecGroup();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerGroup", 0, "IGiKbPubSchema.getBackingGiKb().getTableTSecGroup()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId(), getRequiredTSecGroupId()));
	}

	@Override
	public void setRequiredContainerGroup(long argTenantId,
		int argTSecGroupId) {
		IGiKbPubSchema targetBackingGiKb = IGiKbPubSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGroup-args", 0, "IGiKbPubSchema.getBackingGiKb()");
		}
		IGiKbPubTSecGroupTable targetTable = targetBackingGiKb.getTableTSecGroup();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGroup", 0, "IGiKbSchema.getBackingGiKb().getTableTSecGroup()");
		}
		IGiKbPubTSecGroup found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId, argTSecGroupId);
		if (found == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGroup-args", 0, "found");
		}
		else if (found instanceof IGiKbPubTSecGroup) || (found instanceof IGiKbPubTSecGroup)) {
			super.setRequiredContainerGroup(argTenantId, argTSecGroupId);
		requiredTenantId = argTenantId;
		requiredTSecGroupId = argTSecGroupId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setRequiredContainerGroup-args", "found", found, "IGiKbPubTSecGroupIGiKbPubTSecGroup");
		}
	}

	@Override
	public void setRequiredContainerGroup(IGiKbPubTSecGroup argObj) {

		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerGroup", 1, "argObj");
		}
		else {
			setRequiredTenantId(argObj.getRequiredTenantId());
			setRequiredTSecGroupId(argObj.getRequiredTSecGroupId());
		}
	}

	@Override
	public IGiKbPubTSecGroup getRequiredParentSubGroup(long argTenantId,
		int argIncludeGroupId) {
		IGiKbPubSchema targetBackingGiKb = IGiKbPubSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredParentSubGroup", 0, "IGiKbPubSchema.getBackingGiKb()");
		}
		IGiKbPubTSecGroupTable targetTable = targetBackingGiKb.getTableTSecGroup();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredParentSubGroup", 0, "IGiKbPubSchema.getBackingGiKb().getTableTSecGroup()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId(), getRequiredIncludeGroupId()));
	}

	@Override
	public void setRequiredParentSubGroup(long argTenantId,
		int argIncludeGroupId) {
		IGiKbPubSchema targetBackingGiKb = IGiKbPubSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentSubGroup-args", 0, "IGiKbPubSchema.getBackingGiKb()");
		}
		IGiKbPubTSecGroupTable targetTable = targetBackingGiKb.getTableTSecGroup();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentSubGroup", 0, "IGiKbSchema.getBackingGiKb().getTableTSecGroup()");
		}
		IGiKbPubTSecGroup found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId, argIncludeGroupId);
		if (found == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentSubGroup-args", 0, "found");
		}
		else if (found instanceof IGiKbPubTSecGroup) || (found instanceof IGiKbPubTSecGroup)) {
			super.setRequiredParentSubGroup(argTenantId, argIncludeGroupId);
		requiredTenantId = argTenantId;
		requiredIncludeGroupId = argIncludeGroupId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setRequiredParentSubGroup-args", "found", found, "IGiKbPubTSecGroupIGiKbPubTSecGroup");
		}
	}

	@Override
	public void setRequiredParentSubGroup(IGiKbPubTSecGroup argObj) {

		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setParentSubGroup", 1, "argObj");
		}
		else {
			setRequiredTenantId(argObj.getRequiredTenantId());
			setRequiredIncludeGroupId(argObj.getRequiredTSecGroupId());
		}
	}

	@Override
	public int getRequiredTSecGroupId() {
		return(requiredTSecGroupId);
	}

	@Override
	public void setRequiredTSecGroupId( int value ) {
		if( value < IGiKbPubTSecGrpInc.TSECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredTSecGroupId",
				1,
				"value",
				value,
				IGiKbPubTSecGrpInc.TSECGROUPID_MIN_VALUE );
		}
		requiredTSecGroupId = value;
	}

	@Override
	public int getRequiredIncludeGroupId() {
		return(requiredIncludeGroupId);
	}

	@Override
	public void setRequiredIncludeGroupId( int value ) {
		if( value < IGiKbPubTSecGrpInc.INCLUDEGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredIncludeGroupId",
				1,
				"value",
				value,
				IGiKbPubTSecGrpInc.INCLUDEGROUPID_MIN_VALUE );
		}
		requiredIncludeGroupId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbPubTSecGrpInc rhs ) {
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGrpIncId() != rhs.getRequiredTSecGrpIncId() ) {
				return( false );
			}
			if( getRequiredTSecGroupId() != rhs.getRequiredTSecGroupId() ) {
				return( false );
			}
			if( getRequiredIncludeGroupId() != rhs.getRequiredIncludeGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGrpIncId() != rhs.getRequiredTSecGrpIncId() ) {
				return( false );
			}
			if( getRequiredTSecGroupId() != rhs.getRequiredTSecGroupId() ) {
				return( false );
			}
			if( getRequiredIncludeGroupId() != rhs.getRequiredIncludeGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncHPKey ) {
			IGiKbPubTSecGrpIncHPKey rhs = (IGiKbPubTSecGrpIncHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGrpIncId() != rhs.getRequiredTSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByTenantIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByGroupIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGroupId() != rhs.getRequiredTSecGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByIncludeIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredIncludeGroupId() != rhs.getRequiredIncludeGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByUIncludeIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGroupId() != rhs.getRequiredTSecGroupId() ) {
				return( false );
			}
			if( getRequiredIncludeGroupId() != rhs.getRequiredIncludeGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpInc rhs ) {
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGrpIncId() != rhs.getRequiredTSecGrpIncId() ) {
				return( false );
			}
			if( getRequiredTSecGroupId() != rhs.getRequiredTSecGroupId() ) {
				return( false );
			}
			if( getRequiredIncludeGroupId() != rhs.getRequiredIncludeGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGrpIncId() != rhs.getRequiredTSecGrpIncId() ) {
				return( false );
			}
			if( getRequiredTSecGroupId() != rhs.getRequiredTSecGroupId() ) {
				return( false );
			}
			if( getRequiredIncludeGroupId() != rhs.getRequiredIncludeGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncHPKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGrpIncId() != rhs.getRequiredTSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByTenantIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByGroupIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGroupId() != rhs.getRequiredTSecGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByIncludeIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredIncludeGroupId() != rhs.getRequiredIncludeGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByUIncludeIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGroupId() != rhs.getRequiredTSecGroupId() ) {
				return( false );
			}
			if( getRequiredIncludeGroupId() != rhs.getRequiredIncludeGroupId() ) {
				return( false );
			}
			return( true );
		}
		else {
			return( false );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = 0;
		hashCode = hashCode + getCreatedByUserId().hashCode();
		hashCode = hashCode + getCreatedAt().hashCode();
		hashCode = hashCode + getUpdatedByUserId().hashCode();
		hashCode = hashCode + getUpdatedAt().hashCode();
		hashCode = hashCode + (int)( getRequiredTenantId() );
		hashCode = hashCode + (int)( getRequiredTSecGrpIncId() );
		hashCode = hashCode + getRequiredTSecGroupId();
		hashCode = hashCode + getRequiredIncludeGroupId();
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbPubTSecGrpInc rhs ) {
			cmp = 0;
			{
				cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredTSecGrpIncId() < rhs.getRequiredTSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGrpIncId() > rhs.getRequiredTSecGrpIncId() ) {
				return( 1 );
			}
			if( getRequiredTSecGroupId() < rhs.getRequiredTSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGroupId() > rhs.getRequiredTSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredIncludeGroupId() < rhs.getRequiredIncludeGroupId() ) {
				return( -1 );
			}
			else if( getRequiredIncludeGroupId() > rhs.getRequiredIncludeGroupId() ) {
				return( 1 );
			}
			return( 0 );
 		}
		else if( obj instanceof IGiKbPubTSecGrpIncHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredTSecGrpIncId() < rhs.getRequiredTSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGrpIncId() > rhs.getRequiredTSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncH rhs ) {
			cmp = 0;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredTSecGrpIncId() < rhs.getRequiredTSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGrpIncId() > rhs.getRequiredTSecGrpIncId() ) {
				return( 1 );
			}
			if( getRequiredTSecGroupId() < rhs.getRequiredTSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGroupId() > rhs.getRequiredTSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredIncludeGroupId() < rhs.getRequiredIncludeGroupId() ) {
				return( -1 );
			}
			else if( getRequiredIncludeGroupId() > rhs.getRequiredIncludeGroupId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByTenantIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByGroupIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredTSecGroupId() < rhs.getRequiredTSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGroupId() > rhs.getRequiredTSecGroupId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByIncludeIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredIncludeGroupId() < rhs.getRequiredIncludeGroupId() ) {
				return( -1 );
			}
			else if( getRequiredIncludeGroupId() > rhs.getRequiredIncludeGroupId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByUIncludeIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredTSecGroupId() < rhs.getRequiredTSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGroupId() > rhs.getRequiredTSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredIncludeGroupId() < rhs.getRequiredIncludeGroupId() ) {
				return( -1 );
			}
			else if( getRequiredIncludeGroupId() > rhs.getRequiredIncludeGroupId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpInc rhs ) {
			cmp = 0;
			{
				cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredTSecGrpIncId() < rhs.getRequiredTSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGrpIncId() > rhs.getRequiredTSecGrpIncId() ) {
				return( 1 );
			}
			if( getRequiredTSecGroupId() < rhs.getRequiredTSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGroupId() > rhs.getRequiredTSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredIncludeGroupId() < rhs.getRequiredIncludeGroupId() ) {
				return( -1 );
			}
			else if( getRequiredIncludeGroupId() > rhs.getRequiredIncludeGroupId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredTSecGrpIncId() < rhs.getRequiredTSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGrpIncId() > rhs.getRequiredTSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncH rhs ) {
			cmp = 0;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredTSecGrpIncId() < rhs.getRequiredTSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGrpIncId() > rhs.getRequiredTSecGrpIncId() ) {
				return( 1 );
			}
			if( getRequiredTSecGroupId() < rhs.getRequiredTSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGroupId() > rhs.getRequiredTSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredIncludeGroupId() < rhs.getRequiredIncludeGroupId() ) {
				return( -1 );
			}
			else if( getRequiredIncludeGroupId() > rhs.getRequiredIncludeGroupId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByTenantIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByGroupIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredTSecGroupId() < rhs.getRequiredTSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGroupId() > rhs.getRequiredTSecGroupId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByIncludeIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredIncludeGroupId() < rhs.getRequiredIncludeGroupId() ) {
				return( -1 );
			}
			else if( getRequiredIncludeGroupId() > rhs.getRequiredIncludeGroupId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubTSecGrpIncByUIncludeIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredTSecGroupId() < rhs.getRequiredTSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredTSecGroupId() > rhs.getRequiredTSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredIncludeGroupId() < rhs.getRequiredIncludeGroupId() ) {
				return( -1 );
			}
			else if( getRequiredIncludeGroupId() > rhs.getRequiredIncludeGroupId() ) {
				return( 1 );
			}			return( 0 );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"obj",
				obj,
				null );
		}
	}

	@Override
	public void set( IGiKbPubTSecGrpInc src ) {
		setJustPubTSecGrpInc( src );
	}

	@Override
	public void setTSecGrpInc( IGiKbPubTSecGrpInc src ) {
		setJustPubRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setJustPubRequiredTenantId(src.getRequiredTenantId());
		setJustPubRequiredTSecGrpIncId(src.getRequiredTSecGrpIncId());
		setJustPubRequiredRevision( src.getRequiredRevision() );
		setJustPubCreatedByUserId( src.getCreatedByUserId() );
		setJustPubCreatedAt( src.getCreatedAt() );
		setJustPubUpdatedByUserId( src.getUpdatedByUserId() );
		setJustPubUpdatedAt( src.getUpdatedAt() );
		setJustPubRequiredContainerGroup(src.getRequiredContainerGroup());
		setJustPubRequiredParentSubGroup(src.getRequiredParentSubGroup());
		setJustPubRequiredTSecGroupId(src.getRequiredTSecGroupId());
		setJustPubRequiredIncludeGroupId(src.getRequiredIncludeGroupId());
	}

	@Override
	public void set( IGiKbPubTSecGrpIncH src ) {
		setJustPubTSecGrpInc( src );
	}

	@Override
	public void setTSecGrpInc( IGiKbPubTSecGrpIncH src ) {
		setJustPubRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setJustPubRequiredTenantId(src.getRequiredTenantId());
		setJustPubRequiredTSecGrpIncId(src.getRequiredTSecGrpIncId());
		setJustPubRequiredContainerGroup(src.getRequiredContainerGroup());
		setJustPubRequiredParentSubGroup(src.getRequiredParentSubGroup());
		setJustPubRequiredTSecGroupId(src.getRequiredTSecGroupId());
		setJustPubRequiredIncludeGroupId(src.getRequiredIncludeGroupId());
	}

	@Override
	public void set( IGiKbPubTSecGrpInc src ) {
		setJustPubTSecGrpInc( src );
	}

	@Override
	public void setTSecGrpInc( IGiKbPubTSecGrpInc src ) {
		setJustPubRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setJustPubRequiredTenantId(src.getRequiredTenantId());
		setJustPubRequiredTSecGrpIncId(src.getRequiredTSecGrpIncId());
		setJustPubRequiredRevision( src.getRequiredRevision() );
		setJustPubCreatedByUserId( src.getCreatedByUserId() );
		setJustPubCreatedAt( src.getCreatedAt() );
		setJustPubUpdatedByUserId( src.getUpdatedByUserId() );
		setJustPubUpdatedAt( src.getUpdatedAt() );
		setJustPubRequiredContainerGroup(src.getRequiredContainerGroup());
		setJustPubRequiredParentSubGroup(src.getRequiredParentSubGroup());
		setJustPubRequiredTSecGroupId(src.getRequiredTSecGroupId());
		setJustPubRequiredIncludeGroupId(src.getRequiredIncludeGroupId());
	}

	@Override
	public void set( IGiKbPubTSecGrpIncH src ) {
		setJustPubTSecGrpInc( src );
	}

	@Override
	public void setTSecGrpInc( IGiKbPubTSecGrpIncH src ) {
		setJustPubRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setJustPubRequiredTenantId(src.getRequiredTenantId());
		setJustPubRequiredTSecGrpIncId(src.getRequiredTSecGrpIncId());
		setJustPubRequiredContainerGroup(src.getRequiredContainerGroup());
		setJustPubRequiredParentSubGroup(src.getRequiredParentSubGroup());
		setJustPubRequiredTSecGroupId(src.getRequiredTSecGroupId());
		setJustPubRequiredIncludeGroupId(src.getRequiredIncludeGroupId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment()
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\"" + "\"" + Long.toString( getRequiredTenantId() ) + "\"" + "\"" + Long.toString( getRequiredTSecGrpIncId() ) + "\"" + "\"" + Integer.toString( getRequiredTSecGroupId() ) + "\"" + "\"" + Integer.toString( getRequiredIncludeGroupId() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbPubBuffTSecGrpInc" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
