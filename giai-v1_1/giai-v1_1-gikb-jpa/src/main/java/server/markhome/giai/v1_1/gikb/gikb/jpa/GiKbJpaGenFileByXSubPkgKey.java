// Description: Java 25 JPA implementation of a GenFile by XSubPkg index key object.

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

public class GiKbJpaGenFileByXSubPkgKey
	implements IGiKbGenFileByXSubPkgKey, Comparable<Object>, Serializable
{
	protected Long optionalSubPackageTenantId;
	protected Long optionalSubPackageGelCacheId;
	protected Long optionalSubPackageGelId;
	public GiKbJpaGenFileByXSubPkgKey() {
		optionalSubPackageTenantId = null;
		optionalSubPackageGelCacheId = null;
		optionalSubPackageGelId = null;
	}

	@Override
	public Long getOptionalSubPackageTenantId() {
		return(optionalSubPackageTenantId);
	}

	@Override
	public void setOptionalSubPackageTenantId( Long value ) {
		if( value < IGiKbPubGenFile.SUBPACKAGETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSubPackageTenantId",
				1,
				"value",
				value,
				IGiKbPubGenFile.SUBPACKAGETENANTID_MIN_VALUE );
		}
		optionalSubPackageTenantId = value;
	}

	@Override
	public Long getOptionalSubPackageGelCacheId() {
		return(optionalSubPackageGelCacheId);
	}

	@Override
	public void setOptionalSubPackageGelCacheId( Long value ) {
		if( value < IGiKbPubGenFile.SUBPACKAGEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSubPackageGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenFile.SUBPACKAGEGELCACHEID_MIN_VALUE );
		}
		optionalSubPackageGelCacheId = value;
	}

	@Override
	public Long getOptionalSubPackageGelId() {
		return(optionalSubPackageGelId);
	}

	@Override
	public void setOptionalSubPackageGelId( Long value ) {
		if( value < IGiKbPubGenFile.SUBPACKAGEGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalSubPackageGelId",
				1,
				"value",
				value,
				IGiKbPubGenFile.SUBPACKAGEGELID_MIN_VALUE );
		}
		optionalSubPackageGelId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGenFileByXSubPkgKey) {
			IGiKbGenFileByXSubPkgKey rhs = (IGiKbGenFileByXSubPkgKey)obj;
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenFile) {
			IGiKbGenFile rhs = (IGiKbGenFile)obj;
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenFileH) {
			IGiKbGenFileH rhs = (IGiKbGenFileH)obj;
			if( getOptionalSubPackageTenantId() != null ) {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					if( ! getOptionalSubPackageTenantId().equals( rhs.getOptionalSubPackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					if( ! getOptionalSubPackageGelCacheId().equals( rhs.getOptionalSubPackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					if( ! getOptionalSubPackageGelId().equals( rhs.getOptionalSubPackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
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
		if( getOptionalSubPackageTenantId() != null ) {
			hashCode = hashCode + getOptionalSubPackageTenantId().hashCode();
		}
		if( getOptionalSubPackageGelCacheId() != null ) {
			hashCode = hashCode + getOptionalSubPackageGelCacheId().hashCode();
		}
		if( getOptionalSubPackageGelId() != null ) {
			hashCode = hashCode + getOptionalSubPackageGelId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGenFileByXSubPkgKey) {
			IGiKbGenFileByXSubPkgKey rhs = (IGiKbGenFileByXSubPkgKey)obj;
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenFile) {
			IGiKbGenFile rhs = (IGiKbGenFile)obj;
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenFileH) {
			IGiKbGenFileH rhs = (IGiKbGenFileH)obj;
			if( getOptionalSubPackageTenantId() != null ) {
				Long lhsSubPackageTenantId = getOptionalSubPackageTenantId();
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					Long rhsSubPackageTenantId = rhs.getOptionalSubPackageTenantId();
					cmp = lhsSubPackageTenantId.compareTo( rhsSubPackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelCacheId() != null ) {
				Long lhsSubPackageGelCacheId = getOptionalSubPackageGelCacheId();
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					Long rhsSubPackageGelCacheId = rhs.getOptionalSubPackageGelCacheId();
					cmp = lhsSubPackageGelCacheId.compareTo( rhsSubPackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalSubPackageGelId() != null ) {
				Long lhsSubPackageGelId = getOptionalSubPackageGelId();
				if( rhs.getOptionalSubPackageGelId() != null ) {
					Long rhsSubPackageGelId = rhs.getOptionalSubPackageGelId();
					cmp = lhsSubPackageGelId.compareTo( rhsSubPackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalSubPackageGelId() != null ) {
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
				"IGiKbGenFileByXSubPkgKey, IGiKbGenFile, IGiKbGenFileH");
		}
	}

	public String getXmlAttrFragment() {
		String ret = "" 
			+ " OptionalSubPackageTenantId=" + ( ( getOptionalSubPackageTenantId() == null ) ? "null" : "\"" + getOptionalSubPackageTenantId().toString() + "\"" )
			+ " OptionalSubPackageGelCacheId=" + ( ( getOptionalSubPackageGelCacheId() == null ) ? "null" : "\"" + getOptionalSubPackageGelCacheId().toString() + "\"" )
			+ " OptionalSubPackageGelId=" + ( ( getOptionalSubPackageGelId() == null ) ? "null" : "\"" + getOptionalSubPackageGelId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbGenFileByXSubPkgKey" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
