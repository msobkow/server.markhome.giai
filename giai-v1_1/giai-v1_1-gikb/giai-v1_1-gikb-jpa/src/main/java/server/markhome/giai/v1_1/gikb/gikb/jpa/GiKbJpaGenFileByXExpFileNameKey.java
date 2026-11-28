// Description: Java 25 JPA implementation of a GenFile by XExpFileName index key object.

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

public class GiKbJpaGenFileByXExpFileNameKey
	implements IGiKbGenFileByXExpFileNameKey, Comparable<Object>, Serializable
{
	protected Long optionalExpansionFileNameTenantId;
	protected Long optionalExpansionFileNameGelCacheId;
	protected Long optionalExpansionFileNameGelId;
	public GiKbJpaGenFileByXExpFileNameKey() {
		optionalExpansionFileNameTenantId = null;
		optionalExpansionFileNameGelCacheId = null;
		optionalExpansionFileNameGelId = null;
	}

	@Override
	public Long getOptionalExpansionFileNameTenantId() {
		return(optionalExpansionFileNameTenantId);
	}

	@Override
	public void setOptionalExpansionFileNameTenantId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONFILENAMETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionFileNameTenantId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONFILENAMETENANTID_MIN_VALUE );
		}
		optionalExpansionFileNameTenantId = value;
	}

	@Override
	public Long getOptionalExpansionFileNameGelCacheId() {
		return(optionalExpansionFileNameGelCacheId);
	}

	@Override
	public void setOptionalExpansionFileNameGelCacheId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONFILENAMEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionFileNameGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONFILENAMEGELCACHEID_MIN_VALUE );
		}
		optionalExpansionFileNameGelCacheId = value;
	}

	@Override
	public Long getOptionalExpansionFileNameGelId() {
		return(optionalExpansionFileNameGelId);
	}

	@Override
	public void setOptionalExpansionFileNameGelId( Long value ) {
		if( value < IGiKbPubGenFile.EXPANSIONFILENAMEGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalExpansionFileNameGelId",
				1,
				"value",
				value,
				IGiKbPubGenFile.EXPANSIONFILENAMEGELID_MIN_VALUE );
		}
		optionalExpansionFileNameGelId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGenFileByXExpFileNameKey) {
			IGiKbGenFileByXExpFileNameKey rhs = (IGiKbGenFileByXExpFileNameKey)obj;
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenFile) {
			IGiKbGenFile rhs = (IGiKbGenFile)obj;
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenFileH) {
			IGiKbGenFileH rhs = (IGiKbGenFileH)obj;
			if( getOptionalExpansionFileNameTenantId() != null ) {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					if( ! getOptionalExpansionFileNameTenantId().equals( rhs.getOptionalExpansionFileNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					if( ! getOptionalExpansionFileNameGelCacheId().equals( rhs.getOptionalExpansionFileNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					if( ! getOptionalExpansionFileNameGelId().equals( rhs.getOptionalExpansionFileNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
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
		if( getOptionalExpansionFileNameTenantId() != null ) {
			hashCode = hashCode + getOptionalExpansionFileNameTenantId().hashCode();
		}
		if( getOptionalExpansionFileNameGelCacheId() != null ) {
			hashCode = hashCode + getOptionalExpansionFileNameGelCacheId().hashCode();
		}
		if( getOptionalExpansionFileNameGelId() != null ) {
			hashCode = hashCode + getOptionalExpansionFileNameGelId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGenFileByXExpFileNameKey) {
			IGiKbGenFileByXExpFileNameKey rhs = (IGiKbGenFileByXExpFileNameKey)obj;
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenFile) {
			IGiKbGenFile rhs = (IGiKbGenFile)obj;
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenFileH) {
			IGiKbGenFileH rhs = (IGiKbGenFileH)obj;
			if( getOptionalExpansionFileNameTenantId() != null ) {
				Long lhsExpansionFileNameTenantId = getOptionalExpansionFileNameTenantId();
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					Long rhsExpansionFileNameTenantId = rhs.getOptionalExpansionFileNameTenantId();
					cmp = lhsExpansionFileNameTenantId.compareTo( rhsExpansionFileNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelCacheId() != null ) {
				Long lhsExpansionFileNameGelCacheId = getOptionalExpansionFileNameGelCacheId();
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					Long rhsExpansionFileNameGelCacheId = rhs.getOptionalExpansionFileNameGelCacheId();
					cmp = lhsExpansionFileNameGelCacheId.compareTo( rhsExpansionFileNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalExpansionFileNameGelId() != null ) {
				Long lhsExpansionFileNameGelId = getOptionalExpansionFileNameGelId();
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
					Long rhsExpansionFileNameGelId = rhs.getOptionalExpansionFileNameGelId();
					cmp = lhsExpansionFileNameGelId.compareTo( rhsExpansionFileNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalExpansionFileNameGelId() != null ) {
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
				"IGiKbGenFileByXExpFileNameKey, IGiKbGenFile, IGiKbGenFileH");
		}
	}

	public String getXmlAttrFragment() {
		String ret = "" 
			+ " OptionalExpansionFileNameTenantId=" + ( ( getOptionalExpansionFileNameTenantId() == null ) ? "null" : "\"" + getOptionalExpansionFileNameTenantId().toString() + "\"" )
			+ " OptionalExpansionFileNameGelCacheId=" + ( ( getOptionalExpansionFileNameGelCacheId() == null ) ? "null" : "\"" + getOptionalExpansionFileNameGelCacheId().toString() + "\"" )
			+ " OptionalExpansionFileNameGelId=" + ( ( getOptionalExpansionFileNameGelId() == null ) ? "null" : "\"" + getOptionalExpansionFileNameGelId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbGenFileByXExpFileNameKey" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
