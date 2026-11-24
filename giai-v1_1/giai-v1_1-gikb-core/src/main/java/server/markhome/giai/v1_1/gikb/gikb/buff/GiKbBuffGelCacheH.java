// Description: Java 25 implementation of a GelCache history buffer object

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

public class GiKbBuffGelCacheH
    implements IGiKbGelCacheH, Comparable<Object>, Serializable
{
    protected GiKbBuffGelCacheHPKey pkey;
	protected String requiredCacheName;

    public GiKbBuffGelCacheH() {
            // The primary key member attributes are initialized on construction
            pkey = new GiKbBuffGelCacheHPKey();
		requiredCacheName = IGiKbPubGelCache.CACHENAME_INIT_VALUE;
    }

    @Override
    public int getClassCode() {
            return( IGiKbGelCache.CLASS_CODE );
    }

    @Override
    public IGiKbGelCacheHPKey getPKey() {
        return( pkey );
    }

    @Override
    public void setPKey( IGiKbGelCacheHPKey pkey ) {
        if (pkey != null) {
            if (pkey instanceof GiKbBuffGelCacheHPKey) {
                this.pkey = (GiKbBuffGelCacheHPKey)pkey;
            }
            else {
                throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbBuffGelCacheHPKey");
            }
        }
    }

    @Override
    public CFDbKeyHash256 getAuditClusterId() {
        return pkey.getAuditClusterId();
    }

    @Override
    public void setAuditClusterId(CFDbKeyHash256 auditClusterId) {
        pkey.setAuditClusterId(auditClusterId);
    }

    @Override
    public LocalDateTime getAuditStamp() {
        return pkey.getAuditStamp();
    }

    @Override
    public void setAuditStamp(LocalDateTime auditStamp) {
        pkey.setAuditStamp(auditStamp);
    }

    @Override
    public short getAuditActionId() {
        return pkey.getAuditActionId();
    }

    @Override
    public void setAuditActionId(short auditActionId) {
        pkey.setAuditActionId(auditActionId);
    }

    @Override
    public int getRequiredRevision() {
        return pkey.getRequiredRevision();
    }

    @Override
    public void setRequiredRevision(int revision) {
        pkey.setRequiredRevision(revision);
    }

    @Override
    public CFDbKeyHash256 getAuditSessionId() {
        return pkey.getAuditSessionId();
    }

    @Override
    public void setAuditSessionId(CFDbKeyHash256 auditSessionId) {
        pkey.setAuditSessionId(auditSessionId);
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
        if (obj == null) {
            return( false );
        }
        else if (obj instanceof IGiKbGelCache) {
            IGiKbGelCache rhs = (IGiKbGelCache)obj;
		if (getPKey() != null) {
			if (rhs.getPKey() != null) {
				if (!getPKey().equals(rhs.getPKey())) {
					return( false );
				}
			}
			else {
				return( false );
			}
		}
		else if (rhs.getPKey() != null) {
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
        else if (obj instanceof IGiKbGelCacheH) {
            IGiKbGelCacheH rhs = (IGiKbGelCacheH)obj;
		if (getPKey() != null) {
			if (rhs.getPKey() != null) {
				if (!getPKey().equals(rhs.getPKey())) {
					return( false );
				}
			}
			else {
				return( false );
			}
		}
		else if (rhs.getPKey() != null) {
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
        else if (obj instanceof IGiKbGelCacheHPKey) {
		IGiKbGelCacheHPKey rhs = (IGiKbGelCacheHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
		return( true );
        }
        else if (obj instanceof IGiKbGelCacheByTenantIdxKey) {
            IGiKbGelCacheByTenantIdxKey rhs = (IGiKbGelCacheByTenantIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGelCacheByAltIdxKey) {
            IGiKbGelCacheByAltIdxKey rhs = (IGiKbGelCacheByAltIdxKey)obj;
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
        int hashCode = pkey.hashCode();
		if( getRequiredCacheName() != null ) {
			hashCode = hashCode + getRequiredCacheName().hashCode();
		}
        return( hashCode & 0x7fffffff );
    }

    @Override
    public int compareTo( Object obj ) {
        int cmp;
        if (obj == null) {
            return( 1 );
        }
        else if (obj instanceof IGiKbGelCache) {
		IGiKbGelCache rhs = (IGiKbGelCache)obj;
		if (getPKey() != null) {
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
		else {
			if (rhs.getPKey() != null) {
				return( -1 );
			}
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
        else if (obj instanceof IGiKbGelCacheHPKey) {
        if (getPKey() != null) {
            return( getPKey().compareTo( obj ));
        }
        else {
            return( -1 );
        }
        }
        else if (obj instanceof IGiKbGelCacheH) {
		IGiKbGelCacheH rhs = (IGiKbGelCacheH)obj;
		if (getPKey() != null) {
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
		else {
			if (rhs.getPKey() != null) {
				return( -1 );
			}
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
        else if (obj instanceof IGiKbGelCacheByTenantIdxKey ) {
            IGiKbGelCacheByTenantIdxKey rhs = (IGiKbGelCacheByTenantIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGelCacheByAltIdxKey ) {
            IGiKbGelCacheByAltIdxKey rhs = (IGiKbGelCacheByAltIdxKey)obj;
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
    public void set( IGiKbGelCache src ) {
		setGelCache( src );
    }

	@Override
    public void setGelCache( IGiKbGelCache src ) {
		setRequiredTenantId( src.getRequiredTenantId() );
		setRequiredGelCacheId( src.getRequiredGelCacheId() );
		setRequiredCacheName( src.getRequiredCacheName() );
		setRequiredRevision( src.getRequiredRevision() );
    }

	@Override
    public void set( IGiKbGelCacheH src ) {
		setGelCache( src );
    }

	@Override
    public void setGelCache( IGiKbGelCacheH src ) {
		setRequiredTenantId( src.getRequiredTenantId() );
		setRequiredGelCacheId( src.getRequiredGelCacheId() );
		setRequiredCacheName( src.getRequiredCacheName() );
		setRequiredRevision( src.getRequiredRevision() );
    }

    public String getXmlAttrFragment() {
        String ret = pkey.getXmlAttrFragment()
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredCacheName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredCacheName() ) + "\"";
        return( ret );
    }

    public String toString() {
        String ret = "<GiKbBuffGelCacheH" + getXmlAttrFragment() + "/>";
        return( ret );
    }
}
