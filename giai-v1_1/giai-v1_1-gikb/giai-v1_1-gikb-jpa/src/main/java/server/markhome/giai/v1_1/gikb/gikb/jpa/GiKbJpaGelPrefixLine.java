// Description: Java 25 JPA implementation of a GelPrefixLine entity definition object.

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
	name = "gelprefix", schema = "GiKb11",
	indexes = {
		@Index(name = "GelPrefixLineIdIdx", columnList = "TenantId, GelCacheId, GelInstId", unique = true),
		@Index(name = "GelPrefixLineRemainderInstIdx", columnList = "RemainderTenantId, RemainderGelCacheId, RemainderInstId", unique = false),
		@Index(name = "GelPrefixLineRemainderInstIdxRemainder", columnList = "RemainderTenantIdRemainder, RemainderGelCacheIdRemainder, RemainderInstIdRemainder", unique = false)
	}
)
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorValue("43290")
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaGelPrefixLine extends GiKbJpaGelInstruction
	implements IGiKbGelPrefixLine
{
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumns({
		@JoinColumn( name="RemainderTenantId", referencedColumnName="TenantId" ),
		@JoinColumn( name="RemainderGelCacheId", referencedColumnName="GelCacheId" ),
		@JoinColumn( name="RemainderInstId", referencedColumnName="GelInstId" )
	})
	protected GiKbJpaGelInstruction optionalLookupRemainder;

	@Column( name="PrefixName", nullable=false, length=127 )
	protected String requiredPrefixName;
	@Column( name="RemainderTenantId", nullable=true )
	protected Long optionalRemainderTenantId;
	@Column( name="RemainderGelCacheId", nullable=false )
	protected long requiredRemainderGelCacheId;
	@Column( name="RemainderInstId", nullable=true )
	protected Long optionalRemainderInstId;

	public GiKbJpaGelPrefixLine() {
		super();
		requiredPrefixName = IGiKbPubGelPrefixLine.PREFIXNAME_INIT_VALUE;
		optionalRemainderTenantId = null;
		requiredRemainderGelCacheId = IGiKbPubGelPrefixLine.REMAINDERGELCACHEID_INIT_VALUE;
		optionalRemainderInstId = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGelPrefixLine.CLASS_CODE );
	}

	@Override
	public IGiKbGelInstruction getOptionalLookupRemainder() {
		return(optionalLookupRemainder);
	}

	@Override
	public void setOptionalLookupRemainder(IGiKbGelInstruction argObj) {
		if(argObj == null) {
			optionalLookupRemainder = null;
		}
		else if (argObj instanceof GiKbJpaGelInstruction) {
			optionalLookupRemainder = (GiKbJpaGelInstruction)argObj;
			if (optionalLookupRemainder != null) {
				getPKey().setOptionalRemainderTenantId(optionalLookupRemainder.getRequiredTenantId());
				getPKey().setRequiredRemainderGelCacheId(optionalLookupRemainder.getRequiredGelCacheId());
				getPKey().setOptionalRemainderInstId(optionalLookupRemainder.getRequiredGelInstId());
			}
			else {
				getPKey().setOptionalRemainderTenantId(null);
				getPKey().setOptionalRemainderInstId(null);
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupRemainder", "argObj", argObj, "GiKbJpaGelInstruction");
		}
	}

	@Override
	public void setOptionalLookupRemainder(IGiKbProtGelInstruction argObj) {
		setOptionalLookupRemainder(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setOptionalLookupRemainder(IGiKbPubGelInstruction argObj) {
		setOptionalLookupRemainder(argObj.getRequiredTenantId(),
			argObj.getRequiredGelCacheId(),
			argObj.getRequiredGelInstId());
	}

	@Override
	public void setOptionalLookupRemainder(Long argRemainderTenantId,
		long argRemainderGelCacheId,
		Long argRemainderInstId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupRemainder", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelInstructionTable targetTable = targetBackingSchema.getTableGelInstruction();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupRemainder", 0, "IGiKbSchema.getBackingGiKb().getTableGelInstruction()");
		}
		IGiKbGelInstruction targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argRemainderTenantId, argRemainderGelCacheId, argRemainderInstId);
		setOptionalLookupRemainder(targetRec);
	}

	@Override
	public String getRequiredPrefixName() {
		return(requiredPrefixName);
	}

	public void setRequiredPrefixName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredPrefixName",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredPrefixName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredPrefixName = value;
	}

	@Override
	public Long getOptionalRemainderTenantId() {
		return(optionalRemainderTenantId);
	}

	@Override
	public void setOptionalRemainderTenantId( Long value ) {
		if( value < IGiKbPubGelPrefixLine.REMAINDERTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalRemainderTenantId",
				1,
				"value",
				value,
				IGiKbPubGelPrefixLine.REMAINDERTENANTID_MIN_VALUE );
		}
		optionalRemainderTenantId = value;
	}

	@Override
	public long getRequiredRemainderGelCacheId() {
		return(requiredRemainderGelCacheId);
	}

	@Override
	public void setRequiredRemainderGelCacheId( long value ) {
		if( value < IGiKbPubGelPrefixLine.REMAINDERGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredRemainderGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelPrefixLine.REMAINDERGELCACHEID_MIN_VALUE );
		}
		requiredRemainderGelCacheId = value;
	}

	@Override
	public Long getOptionalRemainderInstId() {
		return(optionalRemainderInstId);
	}

	@Override
	public void setOptionalRemainderInstId( Long value ) {
		if( value < IGiKbPubGelPrefixLine.REMAINDERINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalRemainderInstId",
				1,
				"value",
				value,
				IGiKbPubGelPrefixLine.REMAINDERINSTID_MIN_VALUE );
		}
		optionalRemainderInstId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGelPrefixLine) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelPrefixLine rhs = (IGiKbGelPrefixLine)obj;
			if( getRequiredPrefixName() != null ) {
				if( rhs.getRequiredPrefixName() != null ) {
					if( ! getRequiredPrefixName().equals( rhs.getRequiredPrefixName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredPrefixName() != null ) {
					return( false );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelPrefixLineH) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelPrefixLineH rhs = (IGiKbGelPrefixLineH)obj;
			if( getRequiredPrefixName() != null ) {
				if( rhs.getRequiredPrefixName() != null ) {
					if( ! getRequiredPrefixName().equals( rhs.getRequiredPrefixName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredPrefixName() != null ) {
					return( false );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelInstructionHPKey) {
			return( super.equals(obj) );
		}
		else if (obj instanceof IGiKbGelPrefixLineByRemainderIdxKey) {
			IGiKbGelPrefixLineByRemainderIdxKey rhs = (IGiKbGelPrefixLineByRemainderIdxKey)obj;
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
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
		if( getRequiredPrefixName() != null ) {
			hashCode = hashCode + getRequiredPrefixName().hashCode();
		}
		if( getOptionalRemainderTenantId() != null ) {
			hashCode = hashCode + getOptionalRemainderTenantId().hashCode();
		}
		hashCode = hashCode + (int)( getRequiredRemainderGelCacheId() );
		if( getOptionalRemainderInstId() != null ) {
			hashCode = hashCode + getOptionalRemainderInstId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGelPrefixLine) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelPrefixLine rhs = (IGiKbGelPrefixLine)obj;
			if (getRequiredPrefixName() != null) {
				if (rhs.getRequiredPrefixName() != null) {
					cmp = getRequiredPrefixName().compareTo( rhs.getRequiredPrefixName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredPrefixName() != null) {
				return( -1 );
			}
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelPrefixLineH ) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelPrefixLineH rhs = (IGiKbGelPrefixLineH)obj;
			if (getRequiredPrefixName() != null) {
				if (rhs.getRequiredPrefixName() != null) {
					cmp = getRequiredPrefixName().compareTo( rhs.getRequiredPrefixName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredPrefixName() != null) {
				return( -1 );
			}
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelPrefixLineByRemainderIdxKey) {
			IGiKbGelPrefixLineByRemainderIdxKey rhs = (IGiKbGelPrefixLineByRemainderIdxKey)obj;
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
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
	public void set( IGiKbGelInstruction src ) {
		if( src instanceof IGiKbGelPrefixLine ) {
			setGelPrefixLine( (IGiKbGelPrefixLine)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbJpaGelPrefixLine" );
		}
	}

	@Override
	public void setGelPrefixLine( IGiKbGelPrefixLine src ) {
		super.setGelInstruction( src );
		setOptionalLookupRemainder(src.getOptionalLookupRemainder());
		setRequiredPrefixName(src.getRequiredPrefixName());
		setOptionalRemainderTenantId(src.getOptionalRemainderTenantId());
		setRequiredRemainderGelCacheId(src.getRequiredRemainderGelCacheId());
		setOptionalRemainderInstId(src.getOptionalRemainderInstId());
	}

	@Override
	public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelPrefixLineH ) {
			setGelPrefixLine( (IGiKbGelPrefixLineH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelPrefixLineH" );
		}
	}

	@Override
	public void setGelPrefixLine( IGiKbGelPrefixLineH src ) {
		super.setGelInstruction( src );
		setOptionalLookupRemainder(src.getOptionalRemainderTenantId(),
			src.getRequiredRemainderGelCacheId(),
			src.getOptionalRemainderInstId());
		setRequiredPrefixName(src.getRequiredPrefixName());
		setOptionalRemainderTenantId(src.getOptionalRemainderTenantId());
		setRequiredRemainderGelCacheId(src.getRequiredRemainderGelCacheId());
		setOptionalRemainderInstId(src.getOptionalRemainderInstId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment() 
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredGelInstId=" + "\"" + Long.toString( getRequiredGelInstId() ) + "\""
			+ " RequiredPrefixName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredPrefixName() ) + "\""
			+ " OptionalRemainderTenantId=" + ( ( getOptionalRemainderTenantId() == null ) ? "null" : "\"" + getOptionalRemainderTenantId().toString() + "\"" )
			+ " RequiredRemainderGelCacheId=" + "\"" + Long.toString( getRequiredRemainderGelCacheId() ) + "\""
			+ " OptionalRemainderInstId=" + ( ( getOptionalRemainderInstId() == null ) ? "null" : "\"" + getOptionalRemainderInstId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaGelPrefixLine" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
