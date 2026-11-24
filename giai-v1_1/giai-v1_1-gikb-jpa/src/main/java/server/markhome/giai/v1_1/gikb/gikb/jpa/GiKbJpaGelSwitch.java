// Description: Java 25 JPA implementation of a GelSwitch entity definition object.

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
	name = "gelswitch", schema = "GiKb11",
	indexes = {
		@Index(name = "GelSwitchIdIdx", columnList = "TenantId, GelCacheId, GelInstId", unique = true)
	}
)
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorValue("43294")
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaGelSwitch extends GiKbJpaGelInstruction
	implements IGiKbGelSwitch
{
	@OneToMany(fetch=FetchType.LAZY, mappedBy="requiredParentSwitch")
	protected Set<GiKbJpaGelSwitchLimb> optionalChildrenSwitchLimb;

	@Column( name="ValueExpansion", nullable=false, length=127 )
	protected String requiredValueExpansion;
	@Column( name="NilExpansion", nullable=true, length=127 )
	protected String optionalNilExpansion;
	@Column( name="EmptyExpansion", nullable=true, length=127 )
	protected String optionalEmptyExpansion;
	@Column( name="DefaultExpansion", nullable=false, length=127 )
	protected String requiredDefaultExpansion;

	public GiKbJpaGelSwitch() {
		super();
		requiredValueExpansion = IGiKbPubGelSwitch.VALUEEXPANSION_INIT_VALUE;
		optionalNilExpansion = null;
		optionalEmptyExpansion = null;
		requiredDefaultExpansion = IGiKbPubGelSwitch.DEFAULTEXPANSION_INIT_VALUE;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGelSwitch.CLASS_CODE );
	}

	@Override
	public List<IGiKbGelSwitchLimb> getOptionalChildrenSwitchLimb() {
		List<IGiKbGelSwitchLimb> retlist = (optionalChildrenSwitchLimb != null) ? new ArrayList<>(optionalChildrenSwitchLimb) : new ArrayList<>();
		return( retlist );
	}

	@Override
	public String getRequiredValueExpansion() {
		return(requiredValueExpansion);
	}

	public void setRequiredValueExpansion( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredValueExpansion",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredValueExpansion",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredValueExpansion = value;
	}

	@Override
	public String getOptionalNilExpansion() {
		return(optionalNilExpansion);
	}

	public void setOptionalNilExpansion( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalNilExpansion",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalNilExpansion = value;
	}

	@Override
	public String getOptionalEmptyExpansion() {
		return(optionalEmptyExpansion);
	}

	public void setOptionalEmptyExpansion( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalEmptyExpansion",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalEmptyExpansion = value;
	}

	@Override
	public String getRequiredDefaultExpansion() {
		return(requiredDefaultExpansion);
	}

	public void setRequiredDefaultExpansion( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredDefaultExpansion",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredDefaultExpansion",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredDefaultExpansion = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGelSwitch) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelSwitch rhs = (IGiKbGelSwitch)obj;
			if( getRequiredValueExpansion() != null ) {
				if( rhs.getRequiredValueExpansion() != null ) {
					if( ! getRequiredValueExpansion().equals( rhs.getRequiredValueExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredValueExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					if( ! getOptionalNilExpansion().equals( rhs.getOptionalNilExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					if( ! getOptionalEmptyExpansion().equals( rhs.getOptionalEmptyExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( false );
				}
			}
			if( getRequiredDefaultExpansion() != null ) {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					if( ! getRequiredDefaultExpansion().equals( rhs.getRequiredDefaultExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSwitchH) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelSwitchH rhs = (IGiKbGelSwitchH)obj;
			if( getRequiredValueExpansion() != null ) {
				if( rhs.getRequiredValueExpansion() != null ) {
					if( ! getRequiredValueExpansion().equals( rhs.getRequiredValueExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredValueExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					if( ! getOptionalNilExpansion().equals( rhs.getOptionalNilExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					if( ! getOptionalEmptyExpansion().equals( rhs.getOptionalEmptyExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( false );
				}
			}
			if( getRequiredDefaultExpansion() != null ) {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					if( ! getRequiredDefaultExpansion().equals( rhs.getRequiredDefaultExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelInstructionHPKey) {
			return( super.equals(obj) );
		}
		else {
			return( super.equals(obj) );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = super.hashCode();
		if( getRequiredValueExpansion() != null ) {
			hashCode = hashCode + getRequiredValueExpansion().hashCode();
		}
		if( getOptionalNilExpansion() != null ) {
			hashCode = hashCode + getOptionalNilExpansion().hashCode();
		}
		if( getOptionalEmptyExpansion() != null ) {
			hashCode = hashCode + getOptionalEmptyExpansion().hashCode();
		}
		if( getRequiredDefaultExpansion() != null ) {
			hashCode = hashCode + getRequiredDefaultExpansion().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGelSwitch) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelSwitch rhs = (IGiKbGelSwitch)obj;
			if (getRequiredValueExpansion() != null) {
				if (rhs.getRequiredValueExpansion() != null) {
					cmp = getRequiredValueExpansion().compareTo( rhs.getRequiredValueExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredValueExpansion() != null) {
				return( -1 );
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					cmp = getOptionalNilExpansion().compareTo( rhs.getOptionalNilExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( -1 );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					cmp = getOptionalEmptyExpansion().compareTo( rhs.getOptionalEmptyExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( -1 );
				}
			}
			if (getRequiredDefaultExpansion() != null) {
				if (rhs.getRequiredDefaultExpansion() != null) {
					cmp = getRequiredDefaultExpansion().compareTo( rhs.getRequiredDefaultExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDefaultExpansion() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelSwitchH ) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelSwitchH rhs = (IGiKbGelSwitchH)obj;
			if (getRequiredValueExpansion() != null) {
				if (rhs.getRequiredValueExpansion() != null) {
					cmp = getRequiredValueExpansion().compareTo( rhs.getRequiredValueExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredValueExpansion() != null) {
				return( -1 );
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					cmp = getOptionalNilExpansion().compareTo( rhs.getOptionalNilExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( -1 );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					cmp = getOptionalEmptyExpansion().compareTo( rhs.getOptionalEmptyExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( -1 );
				}
			}
			if (getRequiredDefaultExpansion() != null) {
				if (rhs.getRequiredDefaultExpansion() != null) {
					cmp = getRequiredDefaultExpansion().compareTo( rhs.getRequiredDefaultExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDefaultExpansion() != null) {
				return( -1 );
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
		if( src instanceof IGiKbGelSwitch ) {
			setGelSwitch( (IGiKbGelSwitch)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbJpaGelSwitch" );
		}
	}

	@Override
	public void setGelSwitch( IGiKbGelSwitch src ) {
		super.setGelInstruction( src );
		setRequiredValueExpansion(src.getRequiredValueExpansion());
		setOptionalNilExpansion(src.getOptionalNilExpansion());
		setOptionalEmptyExpansion(src.getOptionalEmptyExpansion());
		setRequiredDefaultExpansion(src.getRequiredDefaultExpansion());
	}

	@Override
	public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelSwitchH ) {
			setGelSwitch( (IGiKbGelSwitchH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelSwitchH" );
		}
	}

	@Override
	public void setGelSwitch( IGiKbGelSwitchH src ) {
		super.setGelInstruction( src );
		setRequiredValueExpansion(src.getRequiredValueExpansion());
		setOptionalNilExpansion(src.getOptionalNilExpansion());
		setOptionalEmptyExpansion(src.getOptionalEmptyExpansion());
		setRequiredDefaultExpansion(src.getRequiredDefaultExpansion());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment() 
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredGelInstId=" + "\"" + Long.toString( getRequiredGelInstId() ) + "\""
			+ " RequiredValueExpansion=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredValueExpansion() ) + "\""
			+ " OptionalNilExpansion=" + ( ( getOptionalNilExpansion() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalNilExpansion() ) + "\"" )
			+ " OptionalEmptyExpansion=" + ( ( getOptionalEmptyExpansion() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalEmptyExpansion() ) + "\"" )
			+ " RequiredDefaultExpansion=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredDefaultExpansion() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaGelSwitch" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
