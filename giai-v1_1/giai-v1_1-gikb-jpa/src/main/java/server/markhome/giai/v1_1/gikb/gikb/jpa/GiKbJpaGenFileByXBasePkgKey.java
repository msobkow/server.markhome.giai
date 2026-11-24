// Description: Java 25 JPA implementation of a GenFile by XBasePkg index key object.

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

public class GiKbJpaGenFileByXBasePkgKey
	implements IGiKbGenFileByXBasePkgKey, Comparable<Object>, Serializable
{
	protected Long optionalBasePackageTenantId;
	protected Long optionalBasePackageGelCacheId;
	protected Long optionalBasePackageGelId;
	public GiKbJpaGenFileByXBasePkgKey() {
		optionalBasePackageTenantId = null;
		optionalBasePackageGelCacheId = null;
		optionalBasePackageGelId = null;
	}

	@Override
	public Long getOptionalBasePackageTenantId() {
		return(optionalBasePackageTenantId);
	}

	@Override
	public void setOptionalBasePackageTenantId( Long value ) {
		if( value < IGiKbPubGenFile.BASEPACKAGETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBasePackageTenantId",
				1,
				"value",
				value,
				IGiKbPubGenFile.BASEPACKAGETENANTID_MIN_VALUE );
		}
		optionalBasePackageTenantId = value;
	}

	@Override
	public Long getOptionalBasePackageGelCacheId() {
		return(optionalBasePackageGelCacheId);
	}

	@Override
	public void setOptionalBasePackageGelCacheId( Long value ) {
		if( value < IGiKbPubGenFile.BASEPACKAGEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBasePackageGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenFile.BASEPACKAGEGELCACHEID_MIN_VALUE );
		}
		optionalBasePackageGelCacheId = value;
	}

	@Override
	public Long getOptionalBasePackageGelId() {
		return(optionalBasePackageGelId);
	}

	@Override
	public void setOptionalBasePackageGelId( Long value ) {
		if( value < IGiKbPubGenFile.BASEPACKAGEGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBasePackageGelId",
				1,
				"value",
				value,
				IGiKbPubGenFile.BASEPACKAGEGELID_MIN_VALUE );
		}
		optionalBasePackageGelId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGenFileByXBasePkgKey) {
			IGiKbGenFileByXBasePkgKey rhs = (IGiKbGenFileByXBasePkgKey)obj;
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenFile) {
			IGiKbGenFile rhs = (IGiKbGenFile)obj;
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenFileH) {
			IGiKbGenFileH rhs = (IGiKbGenFileH)obj;
			if( getOptionalBasePackageTenantId() != null ) {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					if( ! getOptionalBasePackageTenantId().equals( rhs.getOptionalBasePackageTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					if( ! getOptionalBasePackageGelCacheId().equals( rhs.getOptionalBasePackageGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					if( ! getOptionalBasePackageGelId().equals( rhs.getOptionalBasePackageGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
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
		if( getOptionalBasePackageTenantId() != null ) {
			hashCode = hashCode + getOptionalBasePackageTenantId().hashCode();
		}
		if( getOptionalBasePackageGelCacheId() != null ) {
			hashCode = hashCode + getOptionalBasePackageGelCacheId().hashCode();
		}
		if( getOptionalBasePackageGelId() != null ) {
			hashCode = hashCode + getOptionalBasePackageGelId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGenFileByXBasePkgKey) {
			IGiKbGenFileByXBasePkgKey rhs = (IGiKbGenFileByXBasePkgKey)obj;
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenFile) {
			IGiKbGenFile rhs = (IGiKbGenFile)obj;
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenFileH) {
			IGiKbGenFileH rhs = (IGiKbGenFileH)obj;
			if( getOptionalBasePackageTenantId() != null ) {
				Long lhsBasePackageTenantId = getOptionalBasePackageTenantId();
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					Long rhsBasePackageTenantId = rhs.getOptionalBasePackageTenantId();
					cmp = lhsBasePackageTenantId.compareTo( rhsBasePackageTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelCacheId() != null ) {
				Long lhsBasePackageGelCacheId = getOptionalBasePackageGelCacheId();
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					Long rhsBasePackageGelCacheId = rhs.getOptionalBasePackageGelCacheId();
					cmp = lhsBasePackageGelCacheId.compareTo( rhsBasePackageGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBasePackageGelId() != null ) {
				Long lhsBasePackageGelId = getOptionalBasePackageGelId();
				if( rhs.getOptionalBasePackageGelId() != null ) {
					Long rhsBasePackageGelId = rhs.getOptionalBasePackageGelId();
					cmp = lhsBasePackageGelId.compareTo( rhsBasePackageGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBasePackageGelId() != null ) {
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
				"IGiKbGenFileByXBasePkgKey, IGiKbGenFile, IGiKbGenFileH");
		}
	}

	public String getXmlAttrFragment() {
		String ret = "" 
			+ " OptionalBasePackageTenantId=" + ( ( getOptionalBasePackageTenantId() == null ) ? "null" : "\"" + getOptionalBasePackageTenantId().toString() + "\"" )
			+ " OptionalBasePackageGelCacheId=" + ( ( getOptionalBasePackageGelCacheId() == null ) ? "null" : "\"" + getOptionalBasePackageGelCacheId().toString() + "\"" )
			+ " OptionalBasePackageGelId=" + ( ( getOptionalBasePackageGelId() == null ) ? "null" : "\"" + getOptionalBasePackageGelId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbGenFileByXBasePkgKey" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
