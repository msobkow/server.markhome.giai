// Description: Java 25 JPA implementation of a TSecGrpInc entity definition object.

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

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikb.*;

@Entity
@Table(
	name = "TSecInc", schema = "GiKb11",
	indexes = {
		@Index(name = "TSecGrpIncIdIdx", columnList = "TenantId, TSecGrpIncId", unique = true),
		@Index(name = "TSecGrpIncTenantIdx", columnList = "TenantId", unique = false),
		@Index(name = "TSecGrpIncGroupIdx", columnList = "TenantId, TSecGrpId", unique = false),
		@Index(name = "TSecGrpIncIncludeIdx", columnList = "TenantId, IncGrpId", unique = false),
		@Index(name = "TSecGrpIncUIncludeIdx", columnList = "TenantId, TSecGrpId, IncGrpId", unique = true),
		@Index(name = "TSecGrpIncTenantIdxTenant", columnList = "TenantIdTenant", unique = false),
		@Index(name = "TSecGrpIncGroupIdxGroup", columnList = "TenantIdGroup, TSecGrpIdGroup", unique = false),
		@Index(name = "TSecGrpIncIncludeIdxSubGroup", columnList = "TenantIdSubGroup, IncGrpIdSubGroup", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaTSecGrpInc
	implements Comparable<Object>,
		IGiKbTSecGrpInc,
		Serializable
{
	// Embedded id's are package-accessible so that the Repository can dereference the attributes of the primary key
	@AttributeOverrides({
		@AttributeOverride(name="TenantId", column = @Column( name="TenantId", nullable=false ) ),
		@AttributeOverride(name="TSecGrpIncId", column = @Column( name="TSecGrpIncId", nullable=false ) )
	})
	@EmbeddedId
	GiKbJpaTSecGrpIncPKey pkey = new GiKbJpaTSecGrpIncPKey();
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="TenantIdTenant", referencedColumnName="Id" )
	protected GiKbJpaTenant requiredOwnerTenant;
	protected int requiredRevision;

	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumns({
		@JoinColumn( name="TenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="TSecGrpId", referencedColumnName="TSecGroupId" )
	})
	protected GiKbJpaTSecGroup requiredContainerGroup;
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumns({
		@JoinColumn( name="TenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="IncGrpId", referencedColumnName="TSecGroupId" )
	})
	protected GiKbJpaTSecGroup requiredParentSubGroup;

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column = @Column( name="CreatedByUserId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 createdByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_CREATED_BY);

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column = @Column( name="CreatedBySessionId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 createdBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);

	@Column(name="CreatedAt", nullable=false)
	protected LocalDateTime createdAt = LocalDateTime.now();

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column= @Column( name="UpdatedByUserId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 updatedByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_UPDATED_BY);

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column= @Column( name="UpdatedBySessionId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 updatedBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);

	@Column(name="UpdatedAt", nullable=false)
	protected LocalDateTime updatedAt = LocalDateTime.now();
	@Column( name="TSecGrpId", nullable=false )
	protected int requiredTSecGroupId;
	@Column( name="IncGrpId", nullable=false )
	protected int requiredIncludeGroupId;

	public GiKbJpaTSecGrpInc() {
		pkey = new GiKbJpaTSecGrpIncPKey();
		requiredTSecGroupId = IGiKbPubTSecGrpInc.TSECGROUPID_INIT_VALUE;
		requiredIncludeGroupId = IGiKbPubTSecGrpInc.INCLUDEGROUPID_INIT_VALUE;
	}

	@Override
	public int getClassCode() {
		return( IGiKbTSecGrpInc.CLASS_CODE );
	}

	@Override
	public IGiKbTenant getRequiredOwnerTenant() {
		return(requiredOwnerTenant);
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbTenant argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerTenant", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaTenant) {
			requiredOwnerTenant = (GiKbJpaTenant)argObj;
			if (requiredOwnerTenant != null) {
				getPKey().setRequiredTenantId(requiredOwnerTenant.getRequiredId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOwnerTenant", "argObj", argObj, "GiKbJpaTenant");
		}
	
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbProtTenant argObj) {
		setRequiredOwnerTenant(argObj.getRequiredId());
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbPubTenant argObj) {
		setRequiredOwnerTenant(argObj.getRequiredId());
	}

	@Override
	public void setRequiredOwnerTenant(long argTenantId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTenantTable targetTable = targetBackingSchema.getTableTenant();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb().getTableTenant()");
		}
		IGiKbTenant targetRec = targetTable.readDerivedByIdIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId);
		setRequiredOwnerTenant(targetRec);
	}

	@Override
	public IGiKbTSecGroup getRequiredContainerGroup() {
		return(requiredContainerGroup);
	}

	@Override
	public void setRequiredContainerGroup(IGiKbTSecGroup argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerGroup", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaTSecGroup) {
			requiredContainerGroup = (GiKbJpaTSecGroup)argObj;
			if (requiredContainerGroup != null) {
				getPKey().setRequiredTenantId(requiredContainerGroup.getRequiredTenantId());
				getPKey().setRequiredTSecGroupId(requiredContainerGroup.getRequiredTSecGroupId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setContainerGroup", "argObj", argObj, "GiKbJpaTSecGroup");
		}
	}

	@Override
	public void setRequiredContainerGroup(IGiKbProtTSecGroup argObj) {
		setRequiredContainerGroup(argObj.getRequiredTenantId(),
			argObj.getRequiredTSecGroupId());
	}

	@Override
	public void setRequiredContainerGroup(IGiKbPubTSecGroup argObj) {
		setRequiredContainerGroup(argObj.getRequiredTenantId(),
			argObj.getRequiredTSecGroupId());
	}

	@Override
	public void setRequiredContainerGroup(long argTenantId,
		int argTSecGroupId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGroup", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTSecGroupTable targetTable = targetBackingSchema.getTableTSecGroup();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGroup", 0, "IGiKbSchema.getBackingGiKb().getTableTSecGroup()");
		}
		IGiKbTSecGroup targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId, argTSecGroupId);
		setRequiredContainerGroup(targetRec);
	}

	@Override
	public IGiKbTSecGroup getRequiredParentSubGroup() {
		return(requiredParentSubGroup);
	}

	@Override
	public void setRequiredParentSubGroup(IGiKbTSecGroup argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setParentSubGroup", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaTSecGroup) {
			requiredParentSubGroup = (GiKbJpaTSecGroup)argObj;
			if (requiredParentSubGroup != null) {
				getPKey().setRequiredTenantId(requiredParentSubGroup.getRequiredTenantId());
				getPKey().setRequiredIncludeGroupId(requiredParentSubGroup.getRequiredTSecGroupId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setParentSubGroup", "argObj", argObj, "GiKbJpaTSecGroup");
		}
	}

	@Override
	public void setRequiredParentSubGroup(IGiKbProtTSecGroup argObj) {
		setRequiredParentSubGroup(argObj.getRequiredTenantId(),
			argObj.getRequiredTSecGroupId());
	}

	@Override
	public void setRequiredParentSubGroup(IGiKbPubTSecGroup argObj) {
		setRequiredParentSubGroup(argObj.getRequiredTenantId(),
			argObj.getRequiredTSecGroupId());
	}

	@Override
	public void setRequiredParentSubGroup(long argTenantId,
		int argIncludeGroupId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentSubGroup", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTSecGroupTable targetTable = targetBackingSchema.getTableTSecGroup();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentSubGroup", 0, "IGiKbSchema.getBackingGiKb().getTableTSecGroup()");
		}
		IGiKbTSecGroup targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId, argIncludeGroupId);
		setRequiredParentSubGroup(targetRec);
	}

	@Override
	public CFDbKeyHash256 getCreatedByUserId() {
		return( createdByUserId );
	}

	@Override
	public void setCreatedByUserId( CFDbKeyHash256 value ) {
		if (value == null || value.isNull()) {
			throw new CFNullArgumentException(getClass(), "setCreatedByUserId", 1, "value");
		}
		createdByUserId = value;
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( createdAt );
	}

	@Override
	public void setCreatedAt( LocalDateTime value ) {
		if (value == null) {
			throw new CFNullArgumentException(getClass(), "setCreatedAt", 1, "value");
		}
		createdAt = value;
	}

	@Override
	public CFDbKeyHash256 getUpdatedByUserId() {
		return( updatedByUserId );
	}

	@Override
	public void setUpdatedByUserId( CFDbKeyHash256 value ) {
		if (value == null || value.isNull()) {
			throw new CFNullArgumentException(getClass(), "setUpdatedByUserId", 1, "value");
		}
		updatedByUserId = value;
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( updatedAt );
	}

	@Override
	public void setUpdatedAt( LocalDateTime value ) {
		if (value == null) {
			throw new CFNullArgumentException(getClass(), "setUpdatedAt", 1, "value");
		}
		updatedAt = value;
	}

	@Override
	public IGiKbTSecGrpIncPKey getPKey() {
		return pkey;
	}

	@Override
	public void setPKey(IGiKbTSecGrpIncPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else if (!(pkey instanceof GiKbJpaTSecGrpIncPKey)) {
			throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaTSecGrpIncPKey");
		}
		this.pkey = (GiKbJpaTSecGrpIncPKey)pkey;
	}

	@Override
	public long getRequiredTenantId() {
		return( pkey.getRequiredTenantId() );
	}

	@Override
	public void setRequiredTenantId( long requiredTenantId ) {
		pkey.setRequiredTenantId( requiredTenantId );
	}

	@Override
	public long getRequiredTSecGrpIncId() {
		return( pkey.getRequiredTSecGrpIncId() );
	}

	@Override
	public void setRequiredTSecGrpIncId( long requiredTSecGrpIncId ) {
		pkey.setRequiredTSecGrpIncId( requiredTSecGrpIncId );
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
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbTSecGrpInc) {
			IGiKbTSecGrpInc rhs = (IGiKbTSecGrpInc)obj;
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
		else if (obj instanceof IGiKbTSecGrpIncH) {
			IGiKbTSecGrpIncH rhs = (IGiKbTSecGrpIncH)obj;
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
		else if (obj instanceof IGiKbTSecGrpIncHPKey) {
			IGiKbTSecGrpIncHPKey rhs = (IGiKbTSecGrpIncHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGrpIncId() != rhs.getRequiredTSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbTSecGrpIncByTenantIdxKey) {
			IGiKbTSecGrpIncByTenantIdxKey rhs = (IGiKbTSecGrpIncByTenantIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbTSecGrpIncByGroupIdxKey) {
			IGiKbTSecGrpIncByGroupIdxKey rhs = (IGiKbTSecGrpIncByGroupIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredTSecGroupId() != rhs.getRequiredTSecGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbTSecGrpIncByIncludeIdxKey) {
			IGiKbTSecGrpIncByIncludeIdxKey rhs = (IGiKbTSecGrpIncByIncludeIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredIncludeGroupId() != rhs.getRequiredIncludeGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbTSecGrpIncByUIncludeIdxKey) {
			IGiKbTSecGrpIncByUIncludeIdxKey rhs = (IGiKbTSecGrpIncByUIncludeIdxKey)obj;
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
		int hashCode = getPKey().hashCode();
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
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbTSecGrpInc) {
			IGiKbTSecGrpInc rhs = (IGiKbTSecGrpInc)obj;
			if (getPKey() == null) {
				if (rhs.getPKey() != null) {
					return( -1 );
				}
			}
			else {
				if (rhs.getPKey() == null) {
					return( 1 );
				}
				else {
					cmp = getPKey().compareTo(rhs.getPKey());
					if (cmp != 0) {
						return( cmp );
					}
				}
			}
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
		else if (obj instanceof IGiKbTSecGrpIncHPKey) {
			IGiKbTSecGrpIncHPKey rhs = (IGiKbTSecGrpIncHPKey)obj;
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
		else if( obj instanceof IGiKbTSecGrpIncH ) {
			IGiKbTSecGrpIncH rhs = (IGiKbTSecGrpIncH)obj;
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
		else if (obj instanceof IGiKbTSecGrpIncByTenantIdxKey) {
			IGiKbTSecGrpIncByTenantIdxKey rhs = (IGiKbTSecGrpIncByTenantIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbTSecGrpIncByGroupIdxKey) {
			IGiKbTSecGrpIncByGroupIdxKey rhs = (IGiKbTSecGrpIncByGroupIdxKey)obj;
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
			return( 0 );
		}
		else if (obj instanceof IGiKbTSecGrpIncByIncludeIdxKey) {
			IGiKbTSecGrpIncByIncludeIdxKey rhs = (IGiKbTSecGrpIncByIncludeIdxKey)obj;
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
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbTSecGrpIncByUIncludeIdxKey) {
			IGiKbTSecGrpIncByUIncludeIdxKey rhs = (IGiKbTSecGrpIncByUIncludeIdxKey)obj;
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
			}
			return( 0 );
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
	public void set( IGiKbTSecGrpInc src ) {
		setTSecGrpInc( src );
	}

	@Override
	public void setTSecGrpInc( IGiKbTSecGrpInc src ) {
		setRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredTSecGrpIncId(src.getRequiredTSecGrpIncId());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setRequiredContainerGroup(src.getRequiredContainerGroup());
		setRequiredParentSubGroup(src.getRequiredParentSubGroup());
		setRequiredTSecGroupId(src.getRequiredTSecGroupId());
		setRequiredIncludeGroupId(src.getRequiredIncludeGroupId());
	}

	@Override
	public void set( IGiKbTSecGrpIncH src ) {
		setTSecGrpInc( src );
	}

	@Override
	public void setTSecGrpInc( IGiKbTSecGrpIncH src ) {
		setRequiredOwnerTenant(src.getRequiredTenantId());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredTSecGrpIncId(src.getRequiredTSecGrpIncId());
		setRequiredContainerGroup(src.getRequiredTenantId(),
			src.getRequiredTSecGroupId());
		setRequiredParentSubGroup(src.getRequiredTenantId(),
			src.getRequiredIncludeGroupId());
		setRequiredTSecGroupId(src.getRequiredTSecGroupId());
		setRequiredIncludeGroupId(src.getRequiredIncludeGroupId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredTSecGrpIncId=" + "\"" + Long.toString( getRequiredTSecGrpIncId() ) + "\""
			+ " RequiredTSecGroupId=" + "\"" + Integer.toString( getRequiredTSecGroupId() ) + "\""
			+ " RequiredIncludeGroupId=" + "\"" + Integer.toString( getRequiredIncludeGroupId() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaTSecGrpInc" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
