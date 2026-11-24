// Description: Java 25 JPA implementation of a SecApp by UJEEMountIdx index key object.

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

public class GiKbJpaSecAppByUJEEMountIdxKey
	implements IGiKbSecAppByUJEEMountIdxKey, Comparable<Object>, Serializable
{
	protected long requiredClusterId;
	protected String requiredJEEMountName;
	public GiKbJpaSecAppByUJEEMountIdxKey() {
		requiredClusterId = IGiKbPubSecApp.CLUSTERID_INIT_VALUE;
		requiredJEEMountName = IGiKbPubSecApp.JEEMOUNTNAME_INIT_VALUE;
	}

	@Override
	public long getRequiredClusterId() {
		return(getPKey().getRequiredClusterId());
	}

	@Override
	public void setRequiredClusterId( long value ) {
		if( value < IGiKbPubSecApp.CLUSTERID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredClusterId",
				1,
				"value",
				value,
				IGiKbPubSecApp.CLUSTERID_MIN_VALUE );
		}
		getPKey().setRequiredClusterId(value);
	}

	@Override
	public String getRequiredJEEMountName() {
		return(requiredJEEMountName);
	}

	public void setRequiredJEEMountName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredJEEMountName",
				1,
				"value" );
		}
		else if( value.length() > 192 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredJEEMountName",
				1,
				"value.length()",
				value.length(),
				192 );
		}
		requiredJEEMountName = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbSecAppByUJEEMountIdxKey) {
			IGiKbSecAppByUJEEMountIdxKey rhs = (IGiKbSecAppByUJEEMountIdxKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredJEEMountName() != null ) {
				if( rhs.getRequiredJEEMountName() != null ) {
					if( ! getRequiredJEEMountName().equals( rhs.getRequiredJEEMountName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEMountName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecApp) {
			IGiKbSecApp rhs = (IGiKbSecApp)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredJEEMountName() != null ) {
				if( rhs.getRequiredJEEMountName() != null ) {
					if( ! getRequiredJEEMountName().equals( rhs.getRequiredJEEMountName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEMountName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecAppH) {
			IGiKbSecAppH rhs = (IGiKbSecAppH)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredJEEMountName() != null ) {
				if( rhs.getRequiredJEEMountName() != null ) {
					if( ! getRequiredJEEMountName().equals( rhs.getRequiredJEEMountName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEMountName() != null ) {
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
		hashCode = hashCode + (int)( getRequiredClusterId() );
		if( getRequiredJEEMountName() != null ) {
			hashCode = hashCode + getRequiredJEEMountName().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbSecAppByUJEEMountIdxKey) {
			IGiKbSecAppByUJEEMountIdxKey rhs = (IGiKbSecAppByUJEEMountIdxKey)obj;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if (getRequiredJEEMountName() != null) {
				if (rhs.getRequiredJEEMountName() != null) {
					cmp = getRequiredJEEMountName().compareTo( rhs.getRequiredJEEMountName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEMountName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecApp) {
			IGiKbSecApp rhs = (IGiKbSecApp)obj;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if (getRequiredJEEMountName() != null) {
				if (rhs.getRequiredJEEMountName() != null) {
					cmp = getRequiredJEEMountName().compareTo( rhs.getRequiredJEEMountName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEMountName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecAppH) {
			IGiKbSecAppH rhs = (IGiKbSecAppH)obj;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if (getRequiredJEEMountName() != null) {
				if (rhs.getRequiredJEEMountName() != null) {
					cmp = getRequiredJEEMountName().compareTo( rhs.getRequiredJEEMountName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEMountName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else {
			throw new CFUnsupportedClassException(getClass(),
				"compareTo",
				"obj",
				obj,
				"IGiKbSecAppByUJEEMountIdxKey, IGiKbSecApp, IGiKbSecAppH");
		}
	}

	public String getXmlAttrFragment() {
		String ret = "" 
			+ " RequiredClusterId=" + "\"" + Long.toString( getRequiredClusterId() ) + "\""
			+ " RequiredJEEMountName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredJEEMountName() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbSecAppByUJEEMountIdxKey" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
