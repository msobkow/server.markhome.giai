// Description: Java 25 JPA implementation of a RuleCart entity definition object.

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
	name = "kbrulecart", schema = "GiKb11",
	indexes = {
		@Index(name = "RuleCartIdIdx", columnList = "TenantId, Id", unique = true),
		@Index(name = "RuleCartTenant", columnList = "TenantId", unique = false),
		@Index(name = "RuleCartName", columnList = "TenantId, safe_name", unique = true),
		@Index(name = "RuleCartTenantTenant", columnList = "TenantIdTenant", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaRuleCart
	implements Comparable<Object>,
		IGiKbRuleCart,
		Serializable
{
	// Embedded id's are package-accessible so that the Repository can dereference the attributes of the primary key
	@AttributeOverrides({
		@AttributeOverride(name="TenantId", column = @Column( name="TenantId", nullable=false ) ),
		@AttributeOverride(name="Id", column = @Column( name="Id", nullable=false ) )
	})
	@EmbeddedId
	GiKbJpaRuleCartPKey pkey = new GiKbJpaRuleCartPKey();
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="TenantIdTenant", referencedColumnName="Id" )
	protected GiKbJpaTenant requiredContainerTenant;
	@OneToMany(fetch=FetchType.LAZY, mappedBy="requiredContainerCartridge")
	protected Set<GiKbJpaGenItem> optionalComponentsRule;
	protected int requiredRevision;


	@Column( name="safe_name", nullable=false, length=127 )
	protected String requiredName;
	@Column( name="Descr", nullable=true, length=255 )
	protected String optionalDescr;
	@Column( name="RevisionString", nullable=true, length=255 )
	protected String optionalRevisionString;

	public GiKbJpaRuleCart() {
		pkey = new GiKbJpaRuleCartPKey();
		requiredName = IGiKbPubRuleCart.NAME_INIT_VALUE;
		optionalDescr = null;
		optionalRevisionString = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbRuleCart.CLASS_CODE );
	}

	@Override
	public IGiKbTenant getRequiredContainerTenant() {
		return(requiredContainerTenant);
	}

	@Override
	public void setRequiredContainerTenant(IGiKbTenant argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerTenant", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaTenant) {
			requiredContainerTenant = (GiKbJpaTenant)argObj;
			if (requiredContainerTenant != null) {
				getPKey().setRequiredTenantId(requiredContainerTenant.getRequiredId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setContainerTenant", "argObj", argObj, "GiKbJpaTenant");
		}
	
	}

	@Override
	public void setRequiredContainerTenant(IGiKbProtTenant argObj) {
		setRequiredContainerTenant(argObj.getRequiredId());
	}

	@Override
	public void setRequiredContainerTenant(IGiKbPubTenant argObj) {
		setRequiredContainerTenant(argObj.getRequiredId());
	}

	@Override
	public void setRequiredContainerTenant(long argTenantId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerTenant", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTenantTable targetTable = targetBackingSchema.getTableTenant();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerTenant", 0, "IGiKbSchema.getBackingGiKb().getTableTenant()");
		}
		IGiKbTenant targetRec = targetTable.readDerivedByIdIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argTenantId);
		setRequiredContainerTenant(targetRec);
	}

	@Override
	public List<IGiKbGenItem> getOptionalComponentsRule() {
		List<IGiKbGenItem> retlist = (optionalComponentsRule != null) ? new ArrayList<>(optionalComponentsRule) : new ArrayList<>();
		return( retlist );
	}

	@Override
	public IGiKbRuleCartPKey getPKey() {
		return pkey;
	}

	@Override
	public void setPKey(IGiKbRuleCartPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else if (!(pkey instanceof GiKbJpaRuleCartPKey)) {
			throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaRuleCartPKey");
		}
		this.pkey = (GiKbJpaRuleCartPKey)pkey;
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
	public long getRequiredId() {
		return( pkey.getRequiredId() );
	}

	@Override
	public void setRequiredId( long requiredId ) {
		pkey.setRequiredId( requiredId );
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
	public String getRequiredName() {
		return(requiredName);
	}

	public void setRequiredName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredName",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredName = value;
	}

	@Override
	public String getOptionalDescr() {
		return(optionalDescr);
	}

	public void setOptionalDescr( String value ) {
		if( value != null && value.length() > 255 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalDescr",
				1,
				"value.length()",
				value.length(),
				255 );
		}
		optionalDescr = value;
	}

	@Override
	public String getOptionalRevisionString() {
		return(optionalRevisionString);
	}

	public void setOptionalRevisionString( String value ) {
		if( value != null && value.length() > 255 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalRevisionString",
				1,
				"value.length()",
				value.length(),
				255 );
		}
		optionalRevisionString = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbRuleCart) {
			IGiKbRuleCart rhs = (IGiKbRuleCart)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getOptionalDescr() != null ) {
				if( rhs.getOptionalDescr() != null ) {
					if( ! getOptionalDescr().equals( rhs.getOptionalDescr() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalDescr() != null ) {
					return( false );
				}
			}
			if( getOptionalRevisionString() != null ) {
				if( rhs.getOptionalRevisionString() != null ) {
					if( ! getOptionalRevisionString().equals( rhs.getOptionalRevisionString() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRevisionString() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbRuleCartH) {
			IGiKbRuleCartH rhs = (IGiKbRuleCartH)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
			}
			if( getOptionalDescr() != null ) {
				if( rhs.getOptionalDescr() != null ) {
					if( ! getOptionalDescr().equals( rhs.getOptionalDescr() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalDescr() != null ) {
					return( false );
				}
			}
			if( getOptionalRevisionString() != null ) {
				if( rhs.getOptionalRevisionString() != null ) {
					if( ! getOptionalRevisionString().equals( rhs.getOptionalRevisionString() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRevisionString() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbRuleCartHPKey) {
			IGiKbRuleCartHPKey rhs = (IGiKbRuleCartHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbRuleCartByTenantIdxKey) {
			IGiKbRuleCartByTenantIdxKey rhs = (IGiKbRuleCartByTenantIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbRuleCartByNameIdxKey) {
			IGiKbRuleCartByNameIdxKey rhs = (IGiKbRuleCartByNameIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredName() != null ) {
				if( rhs.getRequiredName() != null ) {
					if( ! getRequiredName().equals( rhs.getRequiredName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredName() != null ) {
					return( false );
				}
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
		hashCode = hashCode + (int)( getRequiredId() );
		if( getRequiredName() != null ) {
			hashCode = hashCode + getRequiredName().hashCode();
		}
		if( getOptionalDescr() != null ) {
			hashCode = hashCode + getOptionalDescr().hashCode();
		}
		if( getOptionalRevisionString() != null ) {
			hashCode = hashCode + getOptionalRevisionString().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbRuleCart) {
			IGiKbRuleCart rhs = (IGiKbRuleCart)obj;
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
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getOptionalDescr() != null ) {
				if( rhs.getOptionalDescr() != null ) {
					cmp = getOptionalDescr().compareTo( rhs.getOptionalDescr() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalDescr() != null ) {
					return( -1 );
				}
			}
			if( getOptionalRevisionString() != null ) {
				if( rhs.getOptionalRevisionString() != null ) {
					cmp = getOptionalRevisionString().compareTo( rhs.getOptionalRevisionString() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRevisionString() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbRuleCartHPKey) {
			IGiKbRuleCartHPKey rhs = (IGiKbRuleCartHPKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbRuleCartH ) {
			IGiKbRuleCartH rhs = (IGiKbRuleCartH)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
			}
			if( getOptionalDescr() != null ) {
				if( rhs.getOptionalDescr() != null ) {
					cmp = getOptionalDescr().compareTo( rhs.getOptionalDescr() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalDescr() != null ) {
					return( -1 );
				}
			}
			if( getOptionalRevisionString() != null ) {
				if( rhs.getOptionalRevisionString() != null ) {
					cmp = getOptionalRevisionString().compareTo( rhs.getOptionalRevisionString() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRevisionString() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbRuleCartByTenantIdxKey) {
			IGiKbRuleCartByTenantIdxKey rhs = (IGiKbRuleCartByTenantIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbRuleCartByNameIdxKey) {
			IGiKbRuleCartByNameIdxKey rhs = (IGiKbRuleCartByNameIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if (getRequiredName() != null) {
				if (rhs.getRequiredName() != null) {
					cmp = getRequiredName().compareTo( rhs.getRequiredName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredName() != null) {
				return( -1 );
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
	public void set( IGiKbRuleCart src ) {
		setRuleCart( src );
	}

	@Override
	public void setRuleCart( IGiKbRuleCart src ) {
		setRequiredContainerTenant(src.getRequiredContainerTenant());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredId(src.getRequiredId());
		setRequiredRevision( src.getRequiredRevision() );
		setRequiredName(src.getRequiredName());
		setOptionalDescr(src.getOptionalDescr());
		setOptionalRevisionString(src.getOptionalRevisionString());
	}

	@Override
	public void set( IGiKbRuleCartH src ) {
		setRuleCart( src );
	}

	@Override
	public void setRuleCart( IGiKbRuleCartH src ) {
		setRequiredContainerTenant(src.getRequiredTenantId());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredId(src.getRequiredId());
		setRequiredName(src.getRequiredName());
		setOptionalDescr(src.getOptionalDescr());
		setOptionalRevisionString(src.getOptionalRevisionString());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredId=" + "\"" + Long.toString( getRequiredId() ) + "\""
			+ " RequiredName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredName() ) + "\""
			+ " OptionalDescr=" + ( ( getOptionalDescr() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalDescr() ) + "\"" )
			+ " OptionalRevisionString=" + ( ( getOptionalRevisionString() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalRevisionString() ) + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaRuleCart" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
