// Description: Java 25 JPA implementation of a ToolSet by Tool7Idx index key object.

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

public class GiKbJpaToolSetByTool7IdxKey
	implements IGiKbToolSetByTool7IdxKey, Comparable<Object>, Serializable
{
	protected Short optionalToolId7;
	public GiKbJpaToolSetByTool7IdxKey() {
		optionalToolId7 = null;
	}

	@Override
	public Short getOptionalToolId7() {
		return(optionalToolId7);
	}

	@Override
	public void setOptionalToolId7( Short value ) {
		if( value < IGiKbPubToolSet.TOOLID7_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalToolId7",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID7_MIN_VALUE );
		}
		if( value > IGiKbPubToolSet.TOOLID7_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalToolId7",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID7_MAX_VALUE );
		}
		optionalToolId7 = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbToolSetByTool7IdxKey) {
			IGiKbToolSetByTool7IdxKey rhs = (IGiKbToolSetByTool7IdxKey)obj;
			if( getOptionalToolId7() != null ) {
				if( rhs.getOptionalToolId7() != null ) {
					if( ! getOptionalToolId7().equals( rhs.getOptionalToolId7() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSet) {
			IGiKbToolSet rhs = (IGiKbToolSet)obj;
			if( getOptionalToolId7() != null ) {
				if( rhs.getOptionalToolId7() != null ) {
					if( ! getOptionalToolId7().equals( rhs.getOptionalToolId7() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSetH) {
			IGiKbToolSetH rhs = (IGiKbToolSetH)obj;
			if( getOptionalToolId7() != null ) {
				if( rhs.getOptionalToolId7() != null ) {
					if( ! getOptionalToolId7().equals( rhs.getOptionalToolId7() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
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
		int hashCode = 0;
		if( getOptionalToolId7() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalToolId7();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbToolSetByTool7IdxKey) {
			IGiKbToolSetByTool7IdxKey rhs = (IGiKbToolSetByTool7IdxKey)obj;
			if( getOptionalToolId7() != null ) {
				Short lhsToolId7 = getOptionalToolId7();
				if( rhs.getOptionalToolId7() != null ) {
					Short rhsToolId7 = rhs.getOptionalToolId7();
					cmp = lhsToolId7.compareTo( rhsToolId7 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSet) {
			IGiKbToolSet rhs = (IGiKbToolSet)obj;
			if( getOptionalToolId7() != null ) {
				Short lhsToolId7 = getOptionalToolId7();
				if( rhs.getOptionalToolId7() != null ) {
					Short rhsToolId7 = rhs.getOptionalToolId7();
					cmp = lhsToolId7.compareTo( rhsToolId7 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSetH) {
			IGiKbToolSetH rhs = (IGiKbToolSetH)obj;
			if( getOptionalToolId7() != null ) {
				Short lhsToolId7 = getOptionalToolId7();
				if( rhs.getOptionalToolId7() != null ) {
					Short rhsToolId7 = rhs.getOptionalToolId7();
					cmp = lhsToolId7.compareTo( rhsToolId7 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else {
			throw new CFUnsupportedClassException(getClass(),
				"compareTo",
				"obj",
				obj,
				"IGiKbToolSetByTool7IdxKey, IGiKbToolSet, IGiKbToolSetH");
		}
	}

	public String getXmlAttrFragment() {
		String ret = "" 
			+ " OptionalToolId7=" + ( ( getOptionalToolId7() == null ) ? "null" : "\"" + getOptionalToolId7().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbToolSetByTool7IdxKey" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
