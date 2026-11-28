// Description: Java 25 JPA implementation of a GenRule entity definition object.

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
	name = "kbgenrule", schema = "GiKb11",
	indexes = {
		@Index(name = "GenRuleIdIdx", columnList = "TenantId, CartridgeId, ItemId", unique = true),
		@Index(name = "BodyIdx", columnList = "BodyTenantId, BodyGelCacheId, body_gelid", unique = false)
	}
)
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorValue("43299")
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaGenRule extends GiKbJpaGenItem
	implements IGiKbGenRule
{
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumns({$declSchemaJpaSubservientRelationMemberJoinColumn$$declCommaSchemaJpaSubservientRelationMemberJoinColumn$$declCommaSchemaJpaSubservientRelationMemberJoinColumn$
	})
	protected GiKbJpaGelExecutable optionalComponentsBodyGel;

	@Column( name="DefinedNear", nullable=false, length=2000 )
	protected String requiredDefinedNear;
	@Column( name="Body", nullable=false, length=999999 )
	protected String requiredBody;
	@Column( name="BodyTenantId", nullable=true )
	protected Long optionalBodyTenantId;
	@Column( name="BodyGelCacheId", nullable=true )
	protected Long optionalBodyGelCacheId;
	@Column( name="body_gelid", nullable=true )
	protected Long optionalBodyGelId;

	public GiKbJpaGenRule() {
		super();
		requiredDefinedNear = IGiKbPubGenRule.DEFINEDNEAR_INIT_VALUE;
		requiredBody = IGiKbPubGenRule.BODY_INIT_VALUE;
		optionalBodyTenantId = null;
		optionalBodyGelCacheId = null;
		optionalBodyGelId = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGenRule.CLASS_CODE );
	}

	@Override
	public IGiKbGelExecutable getOptionalComponentsBodyGel() {
		return(optionalComponentsBodyGel);
	}

	@Override
	public String getRequiredDefinedNear() {
		return(requiredDefinedNear);
	}

	public void setRequiredDefinedNear( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredDefinedNear",
				1,
				"value" );
		}
		else if( value.length() > 2000 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredDefinedNear",
				1,
				"value.length()",
				value.length(),
				2000 );
		}
		requiredDefinedNear = value;
	}

	@Override
	public String getRequiredBody() {
		return(requiredBody);
	}

	public void setRequiredBody( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredBody",
				1,
				"value" );
		}
		else if( value.length() > 999999 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredBody",
				1,
				"value.length()",
				value.length(),
				999999 );
		}
		requiredBody = value;
	}

	@Override
	public Long getOptionalBodyTenantId() {
		return(optionalBodyTenantId);
	}

	@Override
	public void setOptionalBodyTenantId( Long value ) {
		if( value < IGiKbPubGenRule.BODYTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBodyTenantId",
				1,
				"value",
				value,
				IGiKbPubGenRule.BODYTENANTID_MIN_VALUE );
		}
		optionalBodyTenantId = value;
	}

	@Override
	public Long getOptionalBodyGelCacheId() {
		return(optionalBodyGelCacheId);
	}

	@Override
	public void setOptionalBodyGelCacheId( Long value ) {
		if( value < IGiKbPubGenRule.BODYGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBodyGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenRule.BODYGELCACHEID_MIN_VALUE );
		}
		optionalBodyGelCacheId = value;
	}

	@Override
	public Long getOptionalBodyGelId() {
		return(optionalBodyGelId);
	}

	@Override
	public void setOptionalBodyGelId( Long value ) {
		if( value < IGiKbPubGenRule.BODYGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBodyGelId",
				1,
				"value",
				value,
				IGiKbPubGenRule.BODYGELID_MIN_VALUE );
		}
		optionalBodyGelId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGenRule) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGenRule rhs = (IGiKbGenRule)obj;
			if( getRequiredDefinedNear() != null ) {
				if( rhs.getRequiredDefinedNear() != null ) {
					if( ! getRequiredDefinedNear().equals( rhs.getRequiredDefinedNear() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDefinedNear() != null ) {
					return( false );
				}
			}
			if( getRequiredBody() != null ) {
				if( rhs.getRequiredBody() != null ) {
					if( ! getRequiredBody().equals( rhs.getRequiredBody() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredBody() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyTenantId() != null ) {
				if( rhs.getOptionalBodyTenantId() != null ) {
					if( ! getOptionalBodyTenantId().equals( rhs.getOptionalBodyTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					if( ! getOptionalBodyGelCacheId().equals( rhs.getOptionalBodyGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				if( rhs.getOptionalBodyGelId() != null ) {
					if( ! getOptionalBodyGelId().equals( rhs.getOptionalBodyGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenRuleH) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGenRuleH rhs = (IGiKbGenRuleH)obj;
			if( getRequiredDefinedNear() != null ) {
				if( rhs.getRequiredDefinedNear() != null ) {
					if( ! getRequiredDefinedNear().equals( rhs.getRequiredDefinedNear() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDefinedNear() != null ) {
					return( false );
				}
			}
			if( getRequiredBody() != null ) {
				if( rhs.getRequiredBody() != null ) {
					if( ! getRequiredBody().equals( rhs.getRequiredBody() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredBody() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyTenantId() != null ) {
				if( rhs.getOptionalBodyTenantId() != null ) {
					if( ! getOptionalBodyTenantId().equals( rhs.getOptionalBodyTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					if( ! getOptionalBodyGelCacheId().equals( rhs.getOptionalBodyGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				if( rhs.getOptionalBodyGelId() != null ) {
					if( ! getOptionalBodyGelId().equals( rhs.getOptionalBodyGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenItemHPKey) {
			return( super.equals(obj) );
		}
		else if (obj instanceof IGiKbGenRuleByBodyIdxKey) {
			IGiKbGenRuleByBodyIdxKey rhs = (IGiKbGenRuleByBodyIdxKey)obj;
			if( getOptionalBodyTenantId() != null ) {
				if( rhs.getOptionalBodyTenantId() != null ) {
					if( ! getOptionalBodyTenantId().equals( rhs.getOptionalBodyTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					if( ! getOptionalBodyGelCacheId().equals( rhs.getOptionalBodyGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				if( rhs.getOptionalBodyGelId() != null ) {
					if( ! getOptionalBodyGelId().equals( rhs.getOptionalBodyGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else {
			return( super.equals(obj) );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = super.hashCode();
		if( getRequiredDefinedNear() != null ) {
			hashCode = hashCode + getRequiredDefinedNear().hashCode();
		}
		if( getRequiredBody() != null ) {
			hashCode = hashCode + getRequiredBody().hashCode();
		}
		if( getOptionalBodyTenantId() != null ) {
			hashCode = hashCode + getOptionalBodyTenantId().hashCode();
		}
		if( getOptionalBodyGelCacheId() != null ) {
			hashCode = hashCode + getOptionalBodyGelCacheId().hashCode();
		}
		if( getOptionalBodyGelId() != null ) {
			hashCode = hashCode + getOptionalBodyGelId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGenRule) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGenRule rhs = (IGiKbGenRule)obj;
			if (getRequiredDefinedNear() != null) {
				if (rhs.getRequiredDefinedNear() != null) {
					cmp = getRequiredDefinedNear().compareTo( rhs.getRequiredDefinedNear() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDefinedNear() != null) {
				return( -1 );
			}
			if (getRequiredBody() != null) {
				if (rhs.getRequiredBody() != null) {
					cmp = getRequiredBody().compareTo( rhs.getRequiredBody() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredBody() != null) {
				return( -1 );
			}
			if( getOptionalBodyTenantId() != null ) {
				Long lhsBodyTenantId = getOptionalBodyTenantId();
				if( rhs.getOptionalBodyTenantId() != null ) {
					Long rhsBodyTenantId = rhs.getOptionalBodyTenantId();
					cmp = lhsBodyTenantId.compareTo( rhsBodyTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				Long lhsBodyGelCacheId = getOptionalBodyGelCacheId();
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					Long rhsBodyGelCacheId = rhs.getOptionalBodyGelCacheId();
					cmp = lhsBodyGelCacheId.compareTo( rhsBodyGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				Long lhsBodyGelId = getOptionalBodyGelId();
				if( rhs.getOptionalBodyGelId() != null ) {
					Long rhsBodyGelId = rhs.getOptionalBodyGelId();
					cmp = lhsBodyGelId.compareTo( rhsBodyGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGenRuleH ) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGenRuleH rhs = (IGiKbGenRuleH)obj;
			if (getRequiredDefinedNear() != null) {
				if (rhs.getRequiredDefinedNear() != null) {
					cmp = getRequiredDefinedNear().compareTo( rhs.getRequiredDefinedNear() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDefinedNear() != null) {
				return( -1 );
			}
			if (getRequiredBody() != null) {
				if (rhs.getRequiredBody() != null) {
					cmp = getRequiredBody().compareTo( rhs.getRequiredBody() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredBody() != null) {
				return( -1 );
			}
			if( getOptionalBodyTenantId() != null ) {
				Long lhsBodyTenantId = getOptionalBodyTenantId();
				if( rhs.getOptionalBodyTenantId() != null ) {
					Long rhsBodyTenantId = rhs.getOptionalBodyTenantId();
					cmp = lhsBodyTenantId.compareTo( rhsBodyTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				Long lhsBodyGelCacheId = getOptionalBodyGelCacheId();
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					Long rhsBodyGelCacheId = rhs.getOptionalBodyGelCacheId();
					cmp = lhsBodyGelCacheId.compareTo( rhsBodyGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				Long lhsBodyGelId = getOptionalBodyGelId();
				if( rhs.getOptionalBodyGelId() != null ) {
					Long rhsBodyGelId = rhs.getOptionalBodyGelId();
					cmp = lhsBodyGelId.compareTo( rhsBodyGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenRuleByBodyIdxKey) {
			IGiKbGenRuleByBodyIdxKey rhs = (IGiKbGenRuleByBodyIdxKey)obj;
			if( getOptionalBodyTenantId() != null ) {
				Long lhsBodyTenantId = getOptionalBodyTenantId();
				if( rhs.getOptionalBodyTenantId() != null ) {
					Long rhsBodyTenantId = rhs.getOptionalBodyTenantId();
					cmp = lhsBodyTenantId.compareTo( rhsBodyTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				Long lhsBodyGelCacheId = getOptionalBodyGelCacheId();
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					Long rhsBodyGelCacheId = rhs.getOptionalBodyGelCacheId();
					cmp = lhsBodyGelCacheId.compareTo( rhsBodyGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				Long lhsBodyGelId = getOptionalBodyGelId();
				if( rhs.getOptionalBodyGelId() != null ) {
					Long rhsBodyGelId = rhs.getOptionalBodyGelId();
					cmp = lhsBodyGelId.compareTo( rhsBodyGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else {
			cmp = super.compareTo(obj);
			return( cmp );
		}
	}

	@Override
	public void set( IGiKbGenItem src ) {
		if( src instanceof IGiKbGenRule ) {
			setGenRule( (IGiKbGenRule)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbJpaGenRule" );
		}
	}

	@Override
	public void setGenRule( IGiKbGenRule src ) {
		super.setGenItem( src );
		setRequiredDefinedNear(src.getRequiredDefinedNear());
		setRequiredBody(src.getRequiredBody());
		setOptionalBodyTenantId(src.getOptionalBodyTenantId());
		setOptionalBodyGelCacheId(src.getOptionalBodyGelCacheId());
		setOptionalBodyGelId(src.getOptionalBodyGelId());
	}

	@Override
	public void set( IGiKbGenItemH src ) {
		if( src instanceof IGiKbGenRuleH ) {
			setGenRule( (IGiKbGenRuleH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGenRuleH" );
		}
	}

	@Override
	public void setGenRule( IGiKbGenRuleH src ) {
		super.setGenItem( src );
		setRequiredDefinedNear(src.getRequiredDefinedNear());
		setRequiredBody(src.getRequiredBody());
		setOptionalBodyTenantId(src.getOptionalBodyTenantId());
		setOptionalBodyGelCacheId(src.getOptionalBodyGelCacheId());
		setOptionalBodyGelId(src.getOptionalBodyGelId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment() 
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredCartridgeId=" + "\"" + Long.toString( getRequiredCartridgeId() ) + "\""
			+ " RequiredItemId=" + "\"" + Long.toString( getRequiredItemId() ) + "\""
			+ " RequiredDefinedNear=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredDefinedNear() ) + "\""
			+ " RequiredBody=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredBody() ) + "\""
			+ " OptionalBodyTenantId=" + ( ( getOptionalBodyTenantId() == null ) ? "null" : "\"" + getOptionalBodyTenantId().toString() + "\"" )
			+ " OptionalBodyGelCacheId=" + ( ( getOptionalBodyGelCacheId() == null ) ? "null" : "\"" + getOptionalBodyGelCacheId().toString() + "\"" )
			+ " OptionalBodyGelId=" + ( ( getOptionalBodyGelId() == null ) ? "null" : "\"" + getOptionalBodyGelId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaGenRule" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
