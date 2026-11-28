// Description: Java 25 implementation of a GelCache buffer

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

package server.markhome.giai.v1_1.gikb.gikb.buff;

import java.lang.reflect.*;
import java.io.*;
import java.math.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

public class GiKbBuffGelCache
	implements IGiKbGelCache, Comparable<Object>, Serializable
{
	protected IGiKbGelCachePKey pkey = new GiKbBuffGelCachePKey();
	protected int requiredRevision;
	protected String requiredCacheName;

	public GiKbBuffGelCache() {
		pkey = new GiKbBuffGelCachePKey();
		requiredCacheName = IGiKbPubGelCache.CACHENAME_INIT_VALUE;
	}

	@Override
	public IGiKbGelCachePKey getPKey() {
		return(pkey);
	}

	@Override
	public void setPKey(IGiKbGelCachePKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else {
			this.pkey = pkey;
		}
	}

	@Override
	public long getRequiredTenantId() {
		return(getPKey().getRequiredTenantId());
	}

	@Override
	public void setRequiredTenantId( long value ) {
		if( value < IGiKbPubGelCache.TENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredTenantId",
				1,
				"value",
				value,
				IGiKbPubGelCache.TENANTID_MIN_VALUE );
		}
		getPKey().setRequiredTenantId(value);
	}

	@Override
	public long getRequiredGelCacheId() {
		return(getPKey().getRequiredGelCacheId());
	}

	@Override
	public void setRequiredGelCacheId( long value ) {
		if( value < IGiKbPubGelCache.GELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelCache.GELCACHEID_MIN_VALUE );
		}
		getPKey().setRequiredGelCacheId(value);
	}

	@Override
	public IGiKbTenant getRequiredOwnerTenant() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTenantTable targetTable = targetBackingGiKb.getTableTenant();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb().getTableTenant()");
		}
		IGiKbTenant targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId());
		return(targetRec);
	}

	@Override
	public IGiKbTenant getRequiredOwnerTenant() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTenantTable targetTable = targetBackingGiKb.getTableTenant();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb().getTableTenant()");
		}
		IGiKbTenant targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId());
		return(targetRec);
	}

	@Override
	public IGiKbTenant getRequiredOwnerTenant() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTenantTable targetTable = targetBackingGiKb.getTableTenant();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerTenant", 0, "IGiKbSchema.getBackingGiKb().getTableTenant()");
		}
		IGiKbPubTenant targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId());
		return(targetRec);
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbTenant argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerTenant", 1, "argObj");
		}
		else {
			setRequiredTenantId(argObj.getRequiredId());
		}
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbProtTenant argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerTenant", 1, "argObj");
		}
		else {
			setRequiredTenantId(argObj.getRequiredId());
		}
	}

	@Override
	public void setRequiredOwnerTenant(IGiKbPubTenant argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerTenant", 1, "argObj");
		}
		else {
			setRequiredTenantId(argObj.getRequiredId());
		}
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
	public int getClassCode() {
		return( IGiKbGelCache.CLASS_CODE );
	}

	@Override
	public String getRequiredCacheName() {
		return(requiredCacheName);
	}

	public void setRequiredCacheName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredCacheName",
				1,
				"value" );
		}
		else if( value.length() > 511 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredCacheName",
				1,
				"value.length()",
				value.length(),
				511 );
		}
		requiredCacheName = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbGelCache rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredCacheName() != null ) {
				if( rhs.getRequiredCacheName() != null ) {
					if( ! getRequiredCacheName().equals( rhs.getRequiredCacheName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCacheName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelCacheH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredCacheName() != null ) {
				if( rhs.getRequiredCacheName() != null ) {
					if( ! getRequiredCacheName().equals( rhs.getRequiredCacheName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCacheName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelCacheHPKey ) {
			IGiKbGelCacheHPKey rhs = (IGiKbGelCacheHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelCacheByTenantIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelCacheByAltIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCacheName() != null ) {
				if( rhs.getRequiredCacheName() != null ) {
					if( ! getRequiredCacheName().equals( rhs.getRequiredCacheName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCacheName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCache rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredCacheName() != null ) {
				if( rhs.getRequiredCacheName() != null ) {
					if( ! getRequiredCacheName().equals( rhs.getRequiredCacheName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCacheName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCacheH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredCacheName() != null ) {
				if( rhs.getRequiredCacheName() != null ) {
					if( ! getRequiredCacheName().equals( rhs.getRequiredCacheName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCacheName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelCacheHPKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelCacheByTenantIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelCacheByAltIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCacheName() != null ) {
				if( rhs.getRequiredCacheName() != null ) {
					if( ! getRequiredCacheName().equals( rhs.getRequiredCacheName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCacheName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelCache rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredCacheName() != null ) {
				if( rhs.getRequiredCacheName() != null ) {
					if( ! getRequiredCacheName().equals( rhs.getRequiredCacheName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCacheName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelCacheH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredCacheName() != null ) {
				if( rhs.getRequiredCacheName() != null ) {
					if( ! getRequiredCacheName().equals( rhs.getRequiredCacheName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCacheName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelCacheHPKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelCacheByTenantIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelCacheByAltIdxKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCacheName() != null ) {
				if( rhs.getRequiredCacheName() != null ) {
					if( ! getRequiredCacheName().equals( rhs.getRequiredCacheName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCacheName() != null ) {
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
		hashCode = hashCode + (int)( getRequiredTenantId() );
		hashCode = hashCode + (int)( getRequiredGelCacheId() );
		if( getRequiredCacheName() != null ) {
			hashCode = hashCode + getRequiredCacheName().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbGelCache rhs ) {
			cmp = 0;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if (getRequiredCacheName() != null) {
				if (rhs.getRequiredCacheName() != null) {
					cmp = getRequiredCacheName().compareTo( rhs.getRequiredCacheName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCacheName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelCacheHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelCacheH rhs ) {
			cmp = 0;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if (getRequiredCacheName() != null) {
				if (rhs.getRequiredCacheName() != null) {
					cmp = getRequiredCacheName().compareTo( rhs.getRequiredCacheName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCacheName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelCacheByTenantIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbGelCacheByAltIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if (getRequiredCacheName() != null) {
				if (rhs.getRequiredCacheName() != null) {
					cmp = getRequiredCacheName().compareTo( rhs.getRequiredCacheName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCacheName() != null) {
				return( -1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelCache rhs ) {
			cmp = 0;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if (getRequiredCacheName() != null) {
				if (rhs.getRequiredCacheName() != null) {
					cmp = getRequiredCacheName().compareTo( rhs.getRequiredCacheName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCacheName() != null) {
				return( -1 );
			}
			return( 0 );
 		}
		else if( obj instanceof IGiKbProtGelCacheHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelCacheH rhs ) {
			cmp = 0;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if (getRequiredCacheName() != null) {
				if (rhs.getRequiredCacheName() != null) {
					cmp = getRequiredCacheName().compareTo( rhs.getRequiredCacheName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCacheName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelCacheByTenantIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelCacheByAltIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if (getRequiredCacheName() != null) {
				if (rhs.getRequiredCacheName() != null) {
					cmp = getRequiredCacheName().compareTo( rhs.getRequiredCacheName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCacheName() != null) {
				return( -1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCache rhs ) {
			cmp = 0;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if (getRequiredCacheName() != null) {
				if (rhs.getRequiredCacheName() != null) {
					cmp = getRequiredCacheName().compareTo( rhs.getRequiredCacheName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCacheName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCacheHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCacheH rhs ) {
			cmp = 0;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
			if (getRequiredCacheName() != null) {
				if (rhs.getRequiredCacheName() != null) {
					cmp = getRequiredCacheName().compareTo( rhs.getRequiredCacheName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCacheName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCacheByTenantIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCacheByAltIdxKey rhs ) {
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if (getRequiredCacheName() != null) {
				if (rhs.getRequiredCacheName() != null) {
					cmp = getRequiredCacheName().compareTo( rhs.getRequiredCacheName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCacheName() != null) {
				return( -1 );
			}			return( 0 );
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
	public void set( IGiKbGelCache src ) {
		setGelCache( src );
	}

	@Override
	public void setGelCache( IGiKbGelCache src ) {
		setRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredRevision( src.getRequiredRevision() );
		setRequiredCacheName(src.getRequiredCacheName());
	}

	@Override
	public void set( IGiKbGelCacheH src ) {
		setGelCache( src );
	}

	@Override
	public void setGelCache( IGiKbGelCacheH src ) {
		setRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredCacheName(src.getRequiredCacheName());
	}

	@Override
	public void set( IGiKbProtGelCache src ) {
		setGelCache( src );
	}

	@Override
	public void setGelCache( IGiKbProtGelCache src ) {
		setRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredRevision( src.getRequiredRevision() );
		setRequiredCacheName(src.getRequiredCacheName());
	}

	@Override
	public void set( IGiKbProtGelCacheH src ) {
		setGelCache( src );
	}

	@Override
	public void setGelCache( IGiKbProtGelCacheH src ) {
		setRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredCacheName(src.getRequiredCacheName());
	}

	@Override
	public void set( IGiKbPubGelCache src ) {
		setGelCache( src );
	}

	@Override
	public void setGelCache( IGiKbPubGelCache src ) {
		setRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredRevision( src.getRequiredRevision() );
		setRequiredCacheName(src.getRequiredCacheName());
	}

	@Override
	public void set( IGiKbPubGelCacheH src ) {
		setGelCache( src );
	}

	@Override
	public void setGelCache( IGiKbPubGelCacheH src ) {
		setRequiredOwnerTenant(src.getRequiredOwnerTenant());
		setRequiredTenantId(src.getRequiredTenantId());
		setRequiredGelCacheId(src.getRequiredGelCacheId());
		setRequiredCacheName(src.getRequiredCacheName());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredCacheName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredCacheName() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbBuffGelCache" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
