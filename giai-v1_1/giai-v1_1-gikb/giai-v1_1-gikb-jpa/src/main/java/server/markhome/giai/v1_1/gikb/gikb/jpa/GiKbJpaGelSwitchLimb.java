// Description: Java 25 JPA implementation of a GelSwitchLimb entity definition object.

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
	name = "gellimb", schema = "GiKb11",
	indexes = {
		@Index(name = "GelSwitchLimbIdIdx", columnList = "TenantId, GelCacheId, GelInstId, LimbName", unique = true),
		@Index(name = "GelSwitchLimbTenantIdx", columnList = "TenantId", unique = false),
		@Index(name = "GelSwitchLimbSwitchIdx", columnList = "TenantId, GelCacheId, GelInstId", unique = false),
		@Index(name = "GelSwitchLimbSwitchIdxSwitch", columnList = "TenantIdSwitch, GelCacheIdSwitch, GelInstIdSwitch", unique = false),
		@Index(name = "GelSwitchLimbTenantIdxTenant", columnList = "TenantIdTenant", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaGelSwitchLimb
	implements Comparable<Object>,
		IGiKbGelSwitchLimb,
		Serializable
{
	// Embedded id's are package-accessible so that the Repository can dereference the attributes of the primary key
	@AttributeOverrides({
		@AttributeOverride(name="TenantId", column = @Column( name="TenantId", nullable=false ) ),
		@AttributeOverride(name="GelCacheId", column = @Column( name="GelCacheId", nullable=false ) ),
		@AttributeOverride(name="GelInstId", column = @Column( name="GelInstId", nullable=false ) ),
		@AttributeOverride(name="LimbName", column = @Column( name="LimbName", nullable=false, length=127 ) )
	})
	@EmbeddedId
	GiKbJpaGelSwitchLimbPKey pkey = new GiKbJpaGelSwitchLimbPKey();
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumns({
		@JoinColumn( name="TenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="GelCacheId", referencedColumnName="GelCacheId" ),
		@JoinColumn( name="GelInstId", referencedColumnName="GelInstId" )
	})
	protected GiKbJpaGelSwitch requiredParentSwitch;
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="TenantIdTenant", referencedColumnName="Id" )
	protected GiKbJpaTenant requiredOwnerTenant;
	protected int requiredRevision;


	@Column( name="LimbExpansion", nullable=false, length=127 )
	protected String requiredLimbExpansion;

	public GiKbJpaGelSwitchLimb() {
		pkey = new GiKbJpaGelSwitchLimbPKey();
		requiredLimbExpansion = IGiKbPubGelSwitchLimb.LIMBEXPANSION_INIT_VALUE;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGelSwitchLimb.CLASS_CODE );
	}

	@Override
	public IGiKbGelSwitch getRequiredParentSwitch() {
		return(requiredParentSwitch);
	}

	@Override
	public void setRequiredParentSwitch(IGiKbGelSwitch argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setParentSwitch", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaGelSwitch) {
			requiredParentSwitch = (GiKbJpaGelSwitch)argObj;
			if (requiredParentSwitch != null) {
				getPKey().setRequiredTenantId(requiredParentSwitch.getRequiredTenantId());
				getPKey().setRequiredGelCacheId(requiredParentSwitch.getRequiredGelCacheId());
				getPKey().setRequiredGelInstId(requiredParentSwitch.getRequiredGelInstId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setParentSwitch", "argObj", argObj, "GiKbJpaGelSwitch");
		}
	
	}

	@Override
	public void setRequiredParentSwitch(IGiKbProtGelSwitch argObj) {
		setRequiredParentSwitch(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setRequiredParentSwitch(IGiKbPubGelSwitch argObj) {
		setRequiredParentSwitch(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setRequiredParentSwitch(long argTenantId,
		long argGelCacheId,
		long argGelInstId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentSwitch", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelSwitchTable targetTable = targetBackingSchema.getTableGelSwitch();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentSwitch", 0, "IGiKbSchema.getBackingGiKb().getTableGelSwitch()");
		}
		IGiKbGelSwitch targetRec = targetTable.readDerivedByPIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId, argGelCacheId, argGelInstId);
		setRequiredParentSwitch(targetRec);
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
	public IGiKbGelSwitchLimbPKey getPKey() {
		return pkey;
	}

	@Override
	public void setPKey(IGiKbGelSwitchLimbPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else if (!(pkey instanceof GiKbJpaGelSwitchLimbPKey)) {
			throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaGelSwitchLimbPKey");
		}
		this.pkey = (GiKbJpaGelSwitchLimbPKey)pkey;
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
	public long getRequiredGelCacheId() {
		return( pkey.getRequiredGelCacheId() );
	}

	@Override
	public void setRequiredGelCacheId( long requiredGelCacheId ) {
		pkey.setRequiredGelCacheId( requiredGelCacheId );
	}

	@Override
	public long getRequiredGelInstId() {
		return( pkey.getRequiredGelInstId() );
	}

	@Override
	public void setRequiredGelInstId( long requiredGelInstId ) {
		pkey.setRequiredGelInstId( requiredGelInstId );
	}

	@Override
	public String getRequiredLimbName() {
		return( pkey.getRequiredLimbName() );
	}

	@Override
	public void setRequiredLimbName( String requiredLimbName ) {
		pkey.setRequiredLimbName( requiredLimbName );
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
	public String getRequiredLimbExpansion() {
		return(requiredLimbExpansion);
	}

	public void setRequiredLimbExpansion( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredLimbExpansion",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredLimbExpansion",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredLimbExpansion = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGelSwitchLimb) {
			IGiKbGelSwitchLimb rhs = (IGiKbGelSwitchLimb)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredLimbName() != null ) {
				if( rhs.getRequiredLimbName() != null ) {
					if( ! getRequiredLimbName().equals( rhs.getRequiredLimbName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbName() != null ) {
					return( false );
				}
			}
			if( getRequiredLimbExpansion() != null ) {
				if( rhs.getRequiredLimbExpansion() != null ) {
					if( ! getRequiredLimbExpansion().equals( rhs.getRequiredLimbExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSwitchLimbH) {
			IGiKbGelSwitchLimbH rhs = (IGiKbGelSwitchLimbH)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredLimbName() != null ) {
				if( rhs.getRequiredLimbName() != null ) {
					if( ! getRequiredLimbName().equals( rhs.getRequiredLimbName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbName() != null ) {
					return( false );
				}
			}
			if( getRequiredLimbExpansion() != null ) {
				if( rhs.getRequiredLimbExpansion() != null ) {
					if( ! getRequiredLimbExpansion().equals( rhs.getRequiredLimbExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSwitchLimbHPKey) {
			IGiKbGelSwitchLimbHPKey rhs = (IGiKbGelSwitchLimbHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredLimbName() != null ) {
				if( rhs.getRequiredLimbName() != null ) {
					if( ! getRequiredLimbName().equals( rhs.getRequiredLimbName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSwitchLimbByTenantIdxKey) {
			IGiKbGelSwitchLimbByTenantIdxKey rhs = (IGiKbGelSwitchLimbByTenantIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSwitchLimbBySwitchIdxKey) {
			IGiKbGelSwitchLimbBySwitchIdxKey rhs = (IGiKbGelSwitchLimbBySwitchIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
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
		hashCode = hashCode + (int)( getRequiredTenantId() );
		hashCode = hashCode + (int)( getRequiredGelCacheId() );
		hashCode = hashCode + (int)( getRequiredGelInstId() );
		if( getRequiredLimbName() != null ) {
			hashCode = hashCode + getRequiredLimbName().hashCode();
		}
		if( getRequiredLimbExpansion() != null ) {
			hashCode = hashCode + getRequiredLimbExpansion().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGelSwitchLimb) {
			IGiKbGelSwitchLimb rhs = (IGiKbGelSwitchLimb)obj;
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
			if (getRequiredLimbExpansion() != null) {
				if (rhs.getRequiredLimbExpansion() != null) {
					cmp = getRequiredLimbExpansion().compareTo( rhs.getRequiredLimbExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLimbExpansion() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSwitchLimbHPKey) {
			IGiKbGelSwitchLimbHPKey rhs = (IGiKbGelSwitchLimbHPKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			if (getRequiredLimbName() != null) {
				if (rhs.getRequiredLimbName() != null) {
					cmp = getRequiredLimbName().compareTo( rhs.getRequiredLimbName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLimbName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelSwitchLimbH ) {
			IGiKbGelSwitchLimbH rhs = (IGiKbGelSwitchLimbH)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			if (getRequiredLimbName() != null) {
				if (rhs.getRequiredLimbName() != null) {
					cmp = getRequiredLimbName().compareTo( rhs.getRequiredLimbName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLimbName() != null) {
				return( -1 );
			}
			if (getRequiredLimbExpansion() != null) {
				if (rhs.getRequiredLimbExpansion() != null) {
					cmp = getRequiredLimbExpansion().compareTo( rhs.getRequiredLimbExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLimbExpansion() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSwitchLimbByTenantIdxKey) {
			IGiKbGelSwitchLimbByTenantIdxKey rhs = (IGiKbGelSwitchLimbByTenantIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSwitchLimbBySwitchIdxKey) {
			IGiKbGelSwitchLimbBySwitchIdxKey rhs = (IGiKbGelSwitchLimbBySwitchIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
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
	public void set( IGiKbGelSwitchLimb src ) {
		setGelSwitchLimb( src );
	}

	@Override
	public void setGelSwitchLimb( IGiKbGelSwitchLimb src ) {
		setRequiredParentSwitch(src.getRequiredParentSwitch());
		setRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredGelInstId(src.getRequiredGelInstId());
		setRequiredLimbName(src.getRequiredLimbName());
		setRequiredRevision( src.getRequiredRevision() );
		setRequiredLimbExpansion(src.getRequiredLimbExpansion());
	}

	@Override
	public void set( IGiKbGelSwitchLimbH src ) {
		setGelSwitchLimb( src );
	}

	@Override
	public void setGelSwitchLimb( IGiKbGelSwitchLimbH src ) {
		setRequiredParentSwitch(src.getRequiredTenantId(),
			src.getRequiredGelCacheId(),
			src.getRequiredGelInstId());
		setRequiredOwnerTenant(src.getRequiredTenantId());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredGelInstId(src.getRequiredGelInstId());
		setRequiredLimbName(src.getRequiredLimbName());
		setRequiredLimbExpansion(src.getRequiredLimbExpansion());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredGelInstId=" + "\"" + Long.toString( getRequiredGelInstId() ) + "\""
			+ " RequiredLimbName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredLimbName() ) + "\""
			+ " RequiredLimbExpansion=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredLimbExpansion() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaGelSwitchLimb" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
