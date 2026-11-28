// Description: Java 25 JPA implementation of GelSwitchLimb history objects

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

/**
 *  GiKbJpaGelSwitchLimbH provides history objects matching the GiKbGelSwitchLimb change history.
 *	Note that because all indexes are historical with multiple instances of history records, the only key that can be unique is the primary key of a history table.
 */
public class GiKbJpaGelSwitchLimbH
    implements IGiKbGelSwitchLimbH, Comparable<Object>, Serializable
{
	@AttributeOverrides({
		@AttributeOverride(name="auditClusterId", column = @Column( name="auditClusterId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) ),
		@AttributeOverride(name="auditStamp", column = @Column( name="auditStamp", nullable=false ) ),
		@AttributeOverride(name="auditAction", column = @Column( name="auditAction", nullable=false ) ),
		@AttributeOverride(name="requiredRevision", column = @Column( name="requiredRevision", nullable=false ) ),
		@AttributeOverride(name="auditSessionId", column = @Column( name="auditSessionId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) ),
		@AttributeOverride(name="TenantId", column = @Column( name="TenantId", nullable=false ) ),
		@AttributeOverride(name="GelCacheId", column = @Column( name="GelCacheId", nullable=false ) ),
		@AttributeOverride(name="GelInstId", column = @Column( name="GelInstId", nullable=false ) ),
		@AttributeOverride(name="LimbName", column = @Column( name="LimbName", nullable=false, length=127 ) )
	})
    protected GiKbJpaGelSwitchLimbHPKey pkey;
	protected String requiredLimbExpansion;

    public GiKbJpaGelSwitchLimbH() {
            // The primary key member attributes are initialized on construction
            pkey = new GiKbJpaGelSwitchLimbHPKey();
		requiredLimbExpansion = IGiKbPubGelSwitchLimb.LIMBEXPANSION_INIT_VALUE;
    }

    @Override
    public int getClassCode() {
            return( IGiKbGelSwitchLimb.CLASS_CODE );
    }

    @Override
    public IGiKbGelSwitchLimbHPKey getPKey() {
        return( pkey );
    }

    @Override
    public void setPKey( IGiKbGelSwitchLimbHPKey pkey ) {
        if (pkey != null) {
            if (pkey instanceof GiKbJpaGelSwitchLimbHPKey) {
                this.pkey = (GiKbJpaGelSwitchLimbHPKey)pkey;
            }
            else {
                throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaGelSwitchLimbHPKey");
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
        return( pkey.getRequiredTenantId() );
    }

    @Override
    public void setRequiredTenantId( long requiredTenantId ) {
        pkey.setRequiredTenantId( requiredTenantId );
    }

    @Override
    public long getRequiredGelCacheId() {
        return( pkey.getRequiredGelCacheId() );
    }

    @Override
    public void setRequiredGelCacheId( long requiredGelCacheId ) {
        pkey.setRequiredGelCacheId( requiredGelCacheId );
    }

    @Override
    public long getRequiredGelInstId() {
        return( pkey.getRequiredGelInstId() );
    }

    @Override
    public void setRequiredGelInstId( long requiredGelInstId ) {
        pkey.setRequiredGelInstId( requiredGelInstId );
    }

    @Override
    public String getRequiredLimbName() {
        return( pkey.getRequiredLimbName() );
    }

    @Override
    public void setRequiredLimbName( String requiredLimbName ) {
        pkey.setRequiredLimbName( requiredLimbName );
    }

	@Override
	public String getRequiredLimbExpansion() {
		return(requiredLimbExpansion);
	}

	public void setRequiredLimbExpansion( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredLimbExpansion",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredLimbExpansion",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredLimbExpansion = value;
	}

    @Override
    public boolean equals( Object obj ) {
        if (obj == null) {
            return( false );
        }
        else if (obj instanceof IGiKbGelSwitchLimb) {
            IGiKbGelSwitchLimb rhs = (IGiKbGelSwitchLimb)obj;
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

			if( getRequiredLimbExpansion() != null ) {
				if( rhs.getRequiredLimbExpansion() != null ) {
					if( ! getRequiredLimbExpansion().equals( rhs.getRequiredLimbExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbExpansion() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IGiKbGelSwitchLimbH) {
            IGiKbGelSwitchLimbH rhs = (IGiKbGelSwitchLimbH)obj;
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

			if( getRequiredLimbExpansion() != null ) {
				if( rhs.getRequiredLimbExpansion() != null ) {
					if( ! getRequiredLimbExpansion().equals( rhs.getRequiredLimbExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbExpansion() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IGiKbGelSwitchLimbHPKey) {
		IGiKbGelSwitchLimbHPKey rhs = (IGiKbGelSwitchLimbHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredLimbName() != null ) {
				if( rhs.getRequiredLimbName() != null ) {
					if( ! getRequiredLimbName().equals( rhs.getRequiredLimbName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredLimbName() != null ) {
					return( false );
				}
			}
		return( true );
        }
        else if (obj instanceof IGiKbGelSwitchLimbByTenantIdxKey) {
            IGiKbGelSwitchLimbByTenantIdxKey rhs = (IGiKbGelSwitchLimbByTenantIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGelSwitchLimbBySwitchIdxKey) {
            IGiKbGelSwitchLimbBySwitchIdxKey rhs = (IGiKbGelSwitchLimbBySwitchIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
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
		if( getRequiredLimbExpansion() != null ) {
			hashCode = hashCode + getRequiredLimbExpansion().hashCode();
		}
        return( hashCode & 0x7fffffff );
    }

    @Override
    public int compareTo( Object obj ) {
        int cmp;
        if (obj == null) {
            return( 1 );
        }
        else if (obj instanceof IGiKbGelSwitchLimb) {
		IGiKbGelSwitchLimb rhs = (IGiKbGelSwitchLimb)obj;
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
			if (getRequiredLimbExpansion() != null) {
				if (rhs.getRequiredLimbExpansion() != null) {
					cmp = getRequiredLimbExpansion().compareTo( rhs.getRequiredLimbExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLimbExpansion() != null) {
				return( -1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGelSwitchLimbHPKey) {
        if (getPKey() != null) {
            return( getPKey().compareTo( obj ));
        }
        else {
            return( -1 );
        }
        }
        else if (obj instanceof IGiKbGelSwitchLimbH) {
		IGiKbGelSwitchLimbH rhs = (IGiKbGelSwitchLimbH)obj;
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
			if (getRequiredLimbExpansion() != null) {
				if (rhs.getRequiredLimbExpansion() != null) {
					cmp = getRequiredLimbExpansion().compareTo( rhs.getRequiredLimbExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredLimbExpansion() != null) {
				return( -1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGelSwitchLimbByTenantIdxKey ) {
            IGiKbGelSwitchLimbByTenantIdxKey rhs = (IGiKbGelSwitchLimbByTenantIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGelSwitchLimbBySwitchIdxKey ) {
            IGiKbGelSwitchLimbBySwitchIdxKey rhs = (IGiKbGelSwitchLimbBySwitchIdxKey)obj;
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
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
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
    public void set( IGiKbGelSwitchLimb src ) {
		setGelSwitchLimb( src );
    }

	@Override
    public void setGelSwitchLimb( IGiKbGelSwitchLimb src ) {
		setRequiredTenantId( src.getRequiredTenantId() );
		setRequiredGelCacheId( src.getRequiredGelCacheId() );
		setRequiredGelInstId( src.getRequiredGelInstId() );
		setRequiredLimbName( src.getRequiredLimbName() );
		setRequiredLimbExpansion( src.getRequiredLimbExpansion() );
		setRequiredRevision( src.getRequiredRevision() );
    }

	@Override
    public void set( IGiKbGelSwitchLimbH src ) {
		setGelSwitchLimb( src );
    }

	@Override
    public void setGelSwitchLimb( IGiKbGelSwitchLimbH src ) {
		setRequiredTenantId( src.getRequiredTenantId() );
		setRequiredGelCacheId( src.getRequiredGelCacheId() );
		setRequiredGelInstId( src.getRequiredGelInstId() );
		setRequiredLimbName( src.getRequiredLimbName() );
		setRequiredLimbExpansion( src.getRequiredLimbExpansion() );
		setRequiredRevision( src.getRequiredRevision() );
    }

    public String getXmlAttrFragment() {
        String ret = pkey.getXmlAttrFragment()
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredLimbExpansion=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredLimbExpansion() ) + "\"";
        return( ret );
    }

    public String toString() {
        String ret = "<GiKbJpaGelSwitchLimbH" + getXmlAttrFragment() + "/>";
        return( ret );
    }
}
