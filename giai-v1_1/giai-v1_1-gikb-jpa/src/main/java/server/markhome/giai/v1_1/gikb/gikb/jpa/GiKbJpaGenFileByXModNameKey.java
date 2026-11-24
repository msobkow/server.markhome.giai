// Description: Java 25 JPA implementation of a GenFile by XModName index key object.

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

public class GiKbJpaGenFileByXModNameKey
	implements IGiKbGenFileByXModNameKey, Comparable<Object>, Serializable
{
	protected Long optionalModuleNameTenantId;
	protected Long optionalModuleNameGelCacheId;
	protected Long optionalModuleNameGelId;
	public GiKbJpaGenFileByXModNameKey() {
		optionalModuleNameTenantId = null;
		optionalModuleNameGelCacheId = null;
		optionalModuleNameGelId = null;
	}

	@Override
	public Long getOptionalModuleNameTenantId() {
		return(optionalModuleNameTenantId);
	}

	@Override
	public void setOptionalModuleNameTenantId( Long value ) {
		if( value < IGiKbPubGenFile.MODULENAMETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalModuleNameTenantId",
				1,
				"value",
				value,
				IGiKbPubGenFile.MODULENAMETENANTID_MIN_VALUE );
		}
		optionalModuleNameTenantId = value;
	}

	@Override
	public Long getOptionalModuleNameGelCacheId() {
		return(optionalModuleNameGelCacheId);
	}

	@Override
	public void setOptionalModuleNameGelCacheId( Long value ) {
		if( value < IGiKbPubGenFile.MODULENAMEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalModuleNameGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenFile.MODULENAMEGELCACHEID_MIN_VALUE );
		}
		optionalModuleNameGelCacheId = value;
	}

	@Override
	public Long getOptionalModuleNameGelId() {
		return(optionalModuleNameGelId);
	}

	@Override
	public void setOptionalModuleNameGelId( Long value ) {
		if( value < IGiKbPubGenFile.MODULENAMEGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalModuleNameGelId",
				1,
				"value",
				value,
				IGiKbPubGenFile.MODULENAMEGELID_MIN_VALUE );
		}
		optionalModuleNameGelId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGenFileByXModNameKey) {
			IGiKbGenFileByXModNameKey rhs = (IGiKbGenFileByXModNameKey)obj;
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenFile) {
			IGiKbGenFile rhs = (IGiKbGenFile)obj;
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenFileH) {
			IGiKbGenFileH rhs = (IGiKbGenFileH)obj;
			if( getOptionalModuleNameTenantId() != null ) {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					if( ! getOptionalModuleNameTenantId().equals( rhs.getOptionalModuleNameTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					if( ! getOptionalModuleNameGelCacheId().equals( rhs.getOptionalModuleNameGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					if( ! getOptionalModuleNameGelId().equals( rhs.getOptionalModuleNameGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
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
		if( getOptionalModuleNameTenantId() != null ) {
			hashCode = hashCode + getOptionalModuleNameTenantId().hashCode();
		}
		if( getOptionalModuleNameGelCacheId() != null ) {
			hashCode = hashCode + getOptionalModuleNameGelCacheId().hashCode();
		}
		if( getOptionalModuleNameGelId() != null ) {
			hashCode = hashCode + getOptionalModuleNameGelId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGenFileByXModNameKey) {
			IGiKbGenFileByXModNameKey rhs = (IGiKbGenFileByXModNameKey)obj;
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenFile) {
			IGiKbGenFile rhs = (IGiKbGenFile)obj;
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenFileH) {
			IGiKbGenFileH rhs = (IGiKbGenFileH)obj;
			if( getOptionalModuleNameTenantId() != null ) {
				Long lhsModuleNameTenantId = getOptionalModuleNameTenantId();
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					Long rhsModuleNameTenantId = rhs.getOptionalModuleNameTenantId();
					cmp = lhsModuleNameTenantId.compareTo( rhsModuleNameTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelCacheId() != null ) {
				Long lhsModuleNameGelCacheId = getOptionalModuleNameGelCacheId();
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					Long rhsModuleNameGelCacheId = rhs.getOptionalModuleNameGelCacheId();
					cmp = lhsModuleNameGelCacheId.compareTo( rhsModuleNameGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalModuleNameGelId() != null ) {
				Long lhsModuleNameGelId = getOptionalModuleNameGelId();
				if( rhs.getOptionalModuleNameGelId() != null ) {
					Long rhsModuleNameGelId = rhs.getOptionalModuleNameGelId();
					cmp = lhsModuleNameGelId.compareTo( rhsModuleNameGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalModuleNameGelId() != null ) {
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
				"IGiKbGenFileByXModNameKey, IGiKbGenFile, IGiKbGenFileH");
		}
	}

	public String getXmlAttrFragment() {
		String ret = "" 
			+ " OptionalModuleNameTenantId=" + ( ( getOptionalModuleNameTenantId() == null ) ? "null" : "\"" + getOptionalModuleNameTenantId().toString() + "\"" )
			+ " OptionalModuleNameGelCacheId=" + ( ( getOptionalModuleNameGelCacheId() == null ) ? "null" : "\"" + getOptionalModuleNameGelCacheId().toString() + "\"" )
			+ " OptionalModuleNameGelId=" + ( ( getOptionalModuleNameGelId() == null ) ? "null" : "\"" + getOptionalModuleNameGelId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbGenFileByXModNameKey" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
