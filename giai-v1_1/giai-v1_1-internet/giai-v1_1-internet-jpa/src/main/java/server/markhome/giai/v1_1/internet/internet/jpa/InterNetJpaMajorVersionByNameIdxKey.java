// Description: Java 25 JPA implementation of a MajorVersion by NameIdx index key object.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.internet.internet.jpa;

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
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;

public class InterNetJpaMajorVersionByNameIdxKey
	implements IInterNetMajorVersionByNameIdxKey, Comparable<Object>, Serializable
{
	protected ICFKeyHash256 requiredSubProjectId;
	protected String requiredName;
	public InterNetJpaMajorVersionByNameIdxKey() {
		requiredSubProjectId = CFDbKeyHash256.fromHex( IInterNetPubMajorVersion.SUBPROJECTID_INIT_VALUE.toString() );
		requiredName = IInterNetPubMajorVersion.NAME_INIT_VALUE;
	}

	@Override
	public ICFKeyHash256 getRequiredSubProjectId() {
		return(requiredSubProjectId);
	}

	public void setRequiredSubProjectId( ICFKeyHash256 value ) {
		if( value == null || value.isNull() ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredSubProjectId",
				1,
				"value" );
		}
		requiredSubProjectId = value;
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
		else if( value.length() > 64 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredName",
				1,
				"value.length()",
				value.length(),
				64 );
		}
		requiredName = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IInterNetMajorVersionByNameIdxKey) {
			IInterNetMajorVersionByNameIdxKey rhs = (IInterNetMajorVersionByNameIdxKey)obj;
			if( getRequiredSubProjectId() != null ) {
				if( rhs.getRequiredSubProjectId() != null ) {
					if( ! getRequiredSubProjectId().equals( rhs.getRequiredSubProjectId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSubProjectId() != null ) {
					return( false );
				}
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
		else if (obj instanceof IInterNetMajorVersion) {
			IInterNetMajorVersion rhs = (IInterNetMajorVersion)obj;
			if( getRequiredSubProjectId() != null ) {
				if( rhs.getRequiredSubProjectId() != null ) {
					if( ! getRequiredSubProjectId().equals( rhs.getRequiredSubProjectId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSubProjectId() != null ) {
					return( false );
				}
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
		else if (obj instanceof IInterNetMajorVersionH) {
			IInterNetMajorVersionH rhs = (IInterNetMajorVersionH)obj;
			if( getRequiredSubProjectId() != null ) {
				if( rhs.getRequiredSubProjectId() != null ) {
					if( ! getRequiredSubProjectId().equals( rhs.getRequiredSubProjectId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredSubProjectId() != null ) {
					return( false );
				}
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
		int hashCode = 0;
		hashCode = hashCode + getRequiredSubProjectId().hashCode();
		if( getRequiredName() != null ) {
			hashCode = hashCode + getRequiredName().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IInterNetMajorVersionByNameIdxKey) {
			IInterNetMajorVersionByNameIdxKey rhs = (IInterNetMajorVersionByNameIdxKey)obj;
			if (getRequiredSubProjectId() != null) {
				if (rhs.getRequiredSubProjectId() != null) {
					cmp = getRequiredSubProjectId().compareTo( rhs.getRequiredSubProjectId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredSubProjectId() != null) {
				return( -1 );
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
		else if (obj instanceof IInterNetMajorVersion) {
			IInterNetMajorVersion rhs = (IInterNetMajorVersion)obj;
			if (getRequiredSubProjectId() != null) {
				if (rhs.getRequiredSubProjectId() != null) {
					cmp = getRequiredSubProjectId().compareTo( rhs.getRequiredSubProjectId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredSubProjectId() != null) {
				return( -1 );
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
		else if (obj instanceof IInterNetMajorVersionH) {
			IInterNetMajorVersionH rhs = (IInterNetMajorVersionH)obj;
			if (getRequiredSubProjectId() != null) {
				if (rhs.getRequiredSubProjectId() != null) {
					cmp = getRequiredSubProjectId().compareTo( rhs.getRequiredSubProjectId() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredSubProjectId() != null) {
				return( -1 );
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
			throw new CFUnsupportedClassException(getClass(),
				"compareTo",
				"obj",
				obj,
				"IInterNetMajorVersionByNameIdxKey, IInterNetMajorVersion, IInterNetMajorVersionH");
		}
	}

	public String getXmlAttrFragment() {
		String ret = "" 
			+ " RequiredSubProjectId=" + "\"" + getRequiredSubProjectId().toString() + "\""
			+ " RequiredName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredName() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<InterNetMajorVersionByNameIdxKey" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
