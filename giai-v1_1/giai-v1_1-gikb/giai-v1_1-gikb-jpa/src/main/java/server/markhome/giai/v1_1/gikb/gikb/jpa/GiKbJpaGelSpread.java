// Description: Java 25 JPA implementation of a GelSpread entity definition object.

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
	name = "gelspred", schema = "GiKb11",
	indexes = {
		@Index(name = "GelSpreadIdIdx", columnList = "TenantId, GelCacheId, GelInstId", unique = true),
		@Index(name = "ExpandBetweenIdx", columnList = "ExpandBetween", unique = false),
		@Index(name = "ExpandBeforeIdx", columnList = "ExpandBefore", unique = false),
		@Index(name = "ExpandFirstIdx", columnList = "ExpandFirst", unique = false),
		@Index(name = "ExpandEachIdx", columnList = "ExpandEach", unique = false),
		@Index(name = "ExpandLastIdx", columnList = "ExpandLast", unique = false),
		@Index(name = "ExpandLoneIdx", columnList = "ExpandLone", unique = false),
		@Index(name = "ExpandEmptyIdx", columnList = "ExpandEmpty", unique = false)
	}
)
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorValue("43288")
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaGelSpread extends GiKbJpaGelInstruction
	implements IGiKbGelSpread
{

	@Column( name="IteratorName", nullable=false, length=127 )
	protected String requiredIteratorName;
	@Column( name="ExpandBetween", nullable=true, length=127 )
	protected String optionalExpandBetween;
	@Column( name="ExpandBefore", nullable=true, length=127 )
	protected String optionalExpandBefore;
	@Column( name="ExpandFirst", nullable=true, length=127 )
	protected String optionalExpandFirst;
	@Column( name="ExpandEach", nullable=false, length=127 )
	protected String requiredExpandEach;
	@Column( name="ExpandLast", nullable=true, length=127 )
	protected String optionalExpandLast;
	@Column( name="ExpandLone", nullable=true, length=127 )
	protected String optionalExpandLone;
	@Column( name="ExpandEmpty", nullable=true, length=127 )
	protected String optionalExpandEmpty;
	@Column( name="ExpandAfter", nullable=true, length=127 )
	protected String optionalExpandAfter;

	public GiKbJpaGelSpread() {
		super();
		requiredIteratorName = IGiKbPubGelSpread.ITERATORNAME_INIT_VALUE;
		optionalExpandBetween = null;
		optionalExpandBefore = null;
		optionalExpandFirst = null;
		requiredExpandEach = IGiKbPubGelSpread.EXPANDEACH_INIT_VALUE;
		optionalExpandLast = null;
		optionalExpandLone = null;
		optionalExpandEmpty = null;
		optionalExpandAfter = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGelSpread.CLASS_CODE );
	}

	@Override
	public String getRequiredIteratorName() {
		return(requiredIteratorName);
	}

	public void setRequiredIteratorName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredIteratorName",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredIteratorName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredIteratorName = value;
	}

	@Override
	public String getOptionalExpandBetween() {
		return(optionalExpandBetween);
	}

	public void setOptionalExpandBetween( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandBetween",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandBetween = value;
	}

	@Override
	public String getOptionalExpandBefore() {
		return(optionalExpandBefore);
	}

	public void setOptionalExpandBefore( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandBefore",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandBefore = value;
	}

	@Override
	public String getOptionalExpandFirst() {
		return(optionalExpandFirst);
	}

	public void setOptionalExpandFirst( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandFirst",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandFirst = value;
	}

	@Override
	public String getRequiredExpandEach() {
		return(requiredExpandEach);
	}

	public void setRequiredExpandEach( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredExpandEach",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredExpandEach",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredExpandEach = value;
	}

	@Override
	public String getOptionalExpandLast() {
		return(optionalExpandLast);
	}

	public void setOptionalExpandLast( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandLast",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandLast = value;
	}

	@Override
	public String getOptionalExpandLone() {
		return(optionalExpandLone);
	}

	public void setOptionalExpandLone( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandLone",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandLone = value;
	}

	@Override
	public String getOptionalExpandEmpty() {
		return(optionalExpandEmpty);
	}

	public void setOptionalExpandEmpty( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandEmpty",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandEmpty = value;
	}

	@Override
	public String getOptionalExpandAfter() {
		return(optionalExpandAfter);
	}

	public void setOptionalExpandAfter( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalExpandAfter",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalExpandAfter = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGelSpread) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelSpread rhs = (IGiKbGelSpread)obj;
			if( getRequiredIteratorName() != null ) {
				if( rhs.getRequiredIteratorName() != null ) {
					if( ! getRequiredIteratorName().equals( rhs.getRequiredIteratorName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredIteratorName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					if( ! getOptionalExpandBetween().equals( rhs.getOptionalExpandBetween() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					if( ! getOptionalExpandBefore().equals( rhs.getOptionalExpandBefore() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					if( ! getOptionalExpandFirst().equals( rhs.getOptionalExpandFirst() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( false );
				}
			}
			if( getRequiredExpandEach() != null ) {
				if( rhs.getRequiredExpandEach() != null ) {
					if( ! getRequiredExpandEach().equals( rhs.getRequiredExpandEach() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredExpandEach() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					if( ! getOptionalExpandLast().equals( rhs.getOptionalExpandLast() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					if( ! getOptionalExpandLone().equals( rhs.getOptionalExpandLone() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					if( ! getOptionalExpandEmpty().equals( rhs.getOptionalExpandEmpty() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					if( ! getOptionalExpandAfter().equals( rhs.getOptionalExpandAfter() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSpreadH) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelSpreadH rhs = (IGiKbGelSpreadH)obj;
			if( getRequiredIteratorName() != null ) {
				if( rhs.getRequiredIteratorName() != null ) {
					if( ! getRequiredIteratorName().equals( rhs.getRequiredIteratorName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredIteratorName() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					if( ! getOptionalExpandBetween().equals( rhs.getOptionalExpandBetween() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					if( ! getOptionalExpandBefore().equals( rhs.getOptionalExpandBefore() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					if( ! getOptionalExpandFirst().equals( rhs.getOptionalExpandFirst() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( false );
				}
			}
			if( getRequiredExpandEach() != null ) {
				if( rhs.getRequiredExpandEach() != null ) {
					if( ! getRequiredExpandEach().equals( rhs.getRequiredExpandEach() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredExpandEach() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					if( ! getOptionalExpandLast().equals( rhs.getOptionalExpandLast() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					if( ! getOptionalExpandLone().equals( rhs.getOptionalExpandLone() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					if( ! getOptionalExpandEmpty().equals( rhs.getOptionalExpandEmpty() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( false );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					if( ! getOptionalExpandAfter().equals( rhs.getOptionalExpandAfter() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelInstructionHPKey) {
			return( super.equals(obj) );
		}
		else if (obj instanceof IGiKbGelSpreadByBetweenIdxKey) {
			IGiKbGelSpreadByBetweenIdxKey rhs = (IGiKbGelSpreadByBetweenIdxKey)obj;
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					if( ! getOptionalExpandBetween().equals( rhs.getOptionalExpandBetween() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSpreadByBeforeIdxKey) {
			IGiKbGelSpreadByBeforeIdxKey rhs = (IGiKbGelSpreadByBeforeIdxKey)obj;
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					if( ! getOptionalExpandBefore().equals( rhs.getOptionalExpandBefore() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSpreadByFirstIdxKey) {
			IGiKbGelSpreadByFirstIdxKey rhs = (IGiKbGelSpreadByFirstIdxKey)obj;
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					if( ! getOptionalExpandFirst().equals( rhs.getOptionalExpandFirst() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSpreadByEachIdxKey) {
			IGiKbGelSpreadByEachIdxKey rhs = (IGiKbGelSpreadByEachIdxKey)obj;
			if( getRequiredExpandEach() != null ) {
				if( rhs.getRequiredExpandEach() != null ) {
					if( ! getRequiredExpandEach().equals( rhs.getRequiredExpandEach() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredExpandEach() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSpreadByLastIdxKey) {
			IGiKbGelSpreadByLastIdxKey rhs = (IGiKbGelSpreadByLastIdxKey)obj;
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					if( ! getOptionalExpandLast().equals( rhs.getOptionalExpandLast() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSpreadByLoneIdxKey) {
			IGiKbGelSpreadByLoneIdxKey rhs = (IGiKbGelSpreadByLoneIdxKey)obj;
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					if( ! getOptionalExpandLone().equals( rhs.getOptionalExpandLone() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGelSpreadByEmptyIdxKey) {
			IGiKbGelSpreadByEmptyIdxKey rhs = (IGiKbGelSpreadByEmptyIdxKey)obj;
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					if( ! getOptionalExpandEmpty().equals( rhs.getOptionalExpandEmpty() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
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
		if( getRequiredIteratorName() != null ) {
			hashCode = hashCode + getRequiredIteratorName().hashCode();
		}
		if( getOptionalExpandBetween() != null ) {
			hashCode = hashCode + getOptionalExpandBetween().hashCode();
		}
		if( getOptionalExpandBefore() != null ) {
			hashCode = hashCode + getOptionalExpandBefore().hashCode();
		}
		if( getOptionalExpandFirst() != null ) {
			hashCode = hashCode + getOptionalExpandFirst().hashCode();
		}
		if( getRequiredExpandEach() != null ) {
			hashCode = hashCode + getRequiredExpandEach().hashCode();
		}
		if( getOptionalExpandLast() != null ) {
			hashCode = hashCode + getOptionalExpandLast().hashCode();
		}
		if( getOptionalExpandLone() != null ) {
			hashCode = hashCode + getOptionalExpandLone().hashCode();
		}
		if( getOptionalExpandEmpty() != null ) {
			hashCode = hashCode + getOptionalExpandEmpty().hashCode();
		}
		if( getOptionalExpandAfter() != null ) {
			hashCode = hashCode + getOptionalExpandAfter().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGelSpread) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelSpread rhs = (IGiKbGelSpread)obj;
			if (getRequiredIteratorName() != null) {
				if (rhs.getRequiredIteratorName() != null) {
					cmp = getRequiredIteratorName().compareTo( rhs.getRequiredIteratorName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredIteratorName() != null) {
				return( -1 );
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					cmp = getOptionalExpandBetween().compareTo( rhs.getOptionalExpandBetween() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					cmp = getOptionalExpandBefore().compareTo( rhs.getOptionalExpandBefore() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					cmp = getOptionalExpandFirst().compareTo( rhs.getOptionalExpandFirst() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( -1 );
				}
			}
			if (getRequiredExpandEach() != null) {
				if (rhs.getRequiredExpandEach() != null) {
					cmp = getRequiredExpandEach().compareTo( rhs.getRequiredExpandEach() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredExpandEach() != null) {
				return( -1 );
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					cmp = getOptionalExpandLast().compareTo( rhs.getOptionalExpandLast() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					cmp = getOptionalExpandLone().compareTo( rhs.getOptionalExpandLone() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					cmp = getOptionalExpandEmpty().compareTo( rhs.getOptionalExpandEmpty() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					cmp = getOptionalExpandAfter().compareTo( rhs.getOptionalExpandAfter() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelSpreadH ) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelSpreadH rhs = (IGiKbGelSpreadH)obj;
			if (getRequiredIteratorName() != null) {
				if (rhs.getRequiredIteratorName() != null) {
					cmp = getRequiredIteratorName().compareTo( rhs.getRequiredIteratorName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredIteratorName() != null) {
				return( -1 );
			}
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					cmp = getOptionalExpandBetween().compareTo( rhs.getOptionalExpandBetween() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					cmp = getOptionalExpandBefore().compareTo( rhs.getOptionalExpandBefore() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					cmp = getOptionalExpandFirst().compareTo( rhs.getOptionalExpandFirst() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( -1 );
				}
			}
			if (getRequiredExpandEach() != null) {
				if (rhs.getRequiredExpandEach() != null) {
					cmp = getRequiredExpandEach().compareTo( rhs.getRequiredExpandEach() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredExpandEach() != null) {
				return( -1 );
			}
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					cmp = getOptionalExpandLast().compareTo( rhs.getOptionalExpandLast() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					cmp = getOptionalExpandLone().compareTo( rhs.getOptionalExpandLone() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					cmp = getOptionalExpandEmpty().compareTo( rhs.getOptionalExpandEmpty() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpandAfter() != null ) {
				if( rhs.getOptionalExpandAfter() != null ) {
					cmp = getOptionalExpandAfter().compareTo( rhs.getOptionalExpandAfter() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandAfter() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSpreadByBetweenIdxKey) {
			IGiKbGelSpreadByBetweenIdxKey rhs = (IGiKbGelSpreadByBetweenIdxKey)obj;
			if( getOptionalExpandBetween() != null ) {
				if( rhs.getOptionalExpandBetween() != null ) {
					cmp = getOptionalExpandBetween().compareTo( rhs.getOptionalExpandBetween() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBetween() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSpreadByBeforeIdxKey) {
			IGiKbGelSpreadByBeforeIdxKey rhs = (IGiKbGelSpreadByBeforeIdxKey)obj;
			if( getOptionalExpandBefore() != null ) {
				if( rhs.getOptionalExpandBefore() != null ) {
					cmp = getOptionalExpandBefore().compareTo( rhs.getOptionalExpandBefore() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandBefore() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSpreadByFirstIdxKey) {
			IGiKbGelSpreadByFirstIdxKey rhs = (IGiKbGelSpreadByFirstIdxKey)obj;
			if( getOptionalExpandFirst() != null ) {
				if( rhs.getOptionalExpandFirst() != null ) {
					cmp = getOptionalExpandFirst().compareTo( rhs.getOptionalExpandFirst() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandFirst() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSpreadByEachIdxKey) {
			IGiKbGelSpreadByEachIdxKey rhs = (IGiKbGelSpreadByEachIdxKey)obj;
			if (getRequiredExpandEach() != null) {
				if (rhs.getRequiredExpandEach() != null) {
					cmp = getRequiredExpandEach().compareTo( rhs.getRequiredExpandEach() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredExpandEach() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSpreadByLastIdxKey) {
			IGiKbGelSpreadByLastIdxKey rhs = (IGiKbGelSpreadByLastIdxKey)obj;
			if( getOptionalExpandLast() != null ) {
				if( rhs.getOptionalExpandLast() != null ) {
					cmp = getOptionalExpandLast().compareTo( rhs.getOptionalExpandLast() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLast() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSpreadByLoneIdxKey) {
			IGiKbGelSpreadByLoneIdxKey rhs = (IGiKbGelSpreadByLoneIdxKey)obj;
			if( getOptionalExpandLone() != null ) {
				if( rhs.getOptionalExpandLone() != null ) {
					cmp = getOptionalExpandLone().compareTo( rhs.getOptionalExpandLone() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandLone() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGelSpreadByEmptyIdxKey) {
			IGiKbGelSpreadByEmptyIdxKey rhs = (IGiKbGelSpreadByEmptyIdxKey)obj;
			if( getOptionalExpandEmpty() != null ) {
				if( rhs.getOptionalExpandEmpty() != null ) {
					cmp = getOptionalExpandEmpty().compareTo( rhs.getOptionalExpandEmpty() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpandEmpty() != null ) {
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
		if( src instanceof IGiKbGelSpread ) {
			setGelSpread( (IGiKbGelSpread)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbJpaGelSpread" );
		}
	}

	@Override
	public void setGelSpread( IGiKbGelSpread src ) {
		super.setGelInstruction( src );
		setRequiredIteratorName(src.getRequiredIteratorName());
		setOptionalExpandBetween(src.getOptionalExpandBetween());
		setOptionalExpandBefore(src.getOptionalExpandBefore());
		setOptionalExpandFirst(src.getOptionalExpandFirst());
		setRequiredExpandEach(src.getRequiredExpandEach());
		setOptionalExpandLast(src.getOptionalExpandLast());
		setOptionalExpandLone(src.getOptionalExpandLone());
		setOptionalExpandEmpty(src.getOptionalExpandEmpty());
		setOptionalExpandAfter(src.getOptionalExpandAfter());
	}

	@Override
	public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelSpreadH ) {
			setGelSpread( (IGiKbGelSpreadH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelSpreadH" );
		}
	}

	@Override
	public void setGelSpread( IGiKbGelSpreadH src ) {
		super.setGelInstruction( src );
		setRequiredIteratorName(src.getRequiredIteratorName());
		setOptionalExpandBetween(src.getOptionalExpandBetween());
		setOptionalExpandBefore(src.getOptionalExpandBefore());
		setOptionalExpandFirst(src.getOptionalExpandFirst());
		setRequiredExpandEach(src.getRequiredExpandEach());
		setOptionalExpandLast(src.getOptionalExpandLast());
		setOptionalExpandLone(src.getOptionalExpandLone());
		setOptionalExpandEmpty(src.getOptionalExpandEmpty());
		setOptionalExpandAfter(src.getOptionalExpandAfter());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment() 
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredGelInstId=" + "\"" + Long.toString( getRequiredGelInstId() ) + "\""
			+ " RequiredIteratorName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredIteratorName() ) + "\""
			+ " OptionalExpandBetween=" + ( ( getOptionalExpandBetween() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandBetween() ) + "\"" )
			+ " OptionalExpandBefore=" + ( ( getOptionalExpandBefore() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandBefore() ) + "\"" )
			+ " OptionalExpandFirst=" + ( ( getOptionalExpandFirst() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandFirst() ) + "\"" )
			+ " RequiredExpandEach=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredExpandEach() ) + "\""
			+ " OptionalExpandLast=" + ( ( getOptionalExpandLast() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandLast() ) + "\"" )
			+ " OptionalExpandLone=" + ( ( getOptionalExpandLone() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandLone() ) + "\"" )
			+ " OptionalExpandEmpty=" + ( ( getOptionalExpandEmpty() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandEmpty() ) + "\"" )
			+ " OptionalExpandAfter=" + ( ( getOptionalExpandAfter() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalExpandAfter() ) + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaGelSpread" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
