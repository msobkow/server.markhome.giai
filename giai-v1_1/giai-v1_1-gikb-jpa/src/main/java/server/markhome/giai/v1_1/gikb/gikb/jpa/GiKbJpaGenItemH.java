// Description: Java 25 JPA implementation of GenItem history objects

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
 *  GiKbJpaGenItemH provides history objects matching the GiKbGenItem change history.
 *	Note that because all indexes are historical with multiple instances of history records, the only key that can be unique is the primary key of a history table.
 */
public class GiKbJpaGenItemH
    implements IGiKbGenItemH, Comparable<Object>, Serializable
{
	@AttributeOverrides({
		@AttributeOverride(name="auditClusterId", column = @Column( name="auditClusterId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) ),
		@AttributeOverride(name="auditStamp", column = @Column( name="auditStamp", nullable=false ) ),
		@AttributeOverride(name="auditAction", column = @Column( name="auditAction", nullable=false ) ),
		@AttributeOverride(name="requiredRevision", column = @Column( name="requiredRevision", nullable=false ) ),
		@AttributeOverride(name="auditSessionId", column = @Column( name="auditSessionId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) ),
		@AttributeOverride(name="TenantId", column = @Column( name="TenantId", nullable=false ) ),
		@AttributeOverride(name="CartridgeId", column = @Column( name="CartridgeId", nullable=false ) ),
		@AttributeOverride(name="ItemId", column = @Column( name="ItemId", nullable=false ) )
	})
    protected GiKbJpaGenItemHPKey pkey;
	protected short requiredRuleTypeId;
	protected String requiredName;
	protected short requiredToolSetId;
	protected Short optionalScopeDefId;
	protected short requiredGenDefId;
	protected Long optionalGelExecutableTenantId;
	protected Long optionalGelExecutableGelCacheId;
	protected Long optionalGelExecutableId;
	protected Long optionalProbeTenantId;
	protected Long optionalProbeCartridgeId;
	protected Long optionalProbeGenItemId;

    public GiKbJpaGenItemH() {
            // The primary key member attributes are initialized on construction
            pkey = new GiKbJpaGenItemHPKey();
		requiredRuleTypeId = IGiKbPubGenItem.RULETYPEID_INIT_VALUE;
		requiredName = IGiKbPubGenItem.NAME_INIT_VALUE;
		requiredToolSetId = IGiKbPubGenItem.TOOLSETID_INIT_VALUE;
		optionalScopeDefId = null;
		requiredGenDefId = IGiKbPubGenItem.GENDEFID_INIT_VALUE;
		optionalGelExecutableTenantId = null;
		optionalGelExecutableGelCacheId = null;
		optionalGelExecutableId = null;
		optionalProbeTenantId = null;
		optionalProbeCartridgeId = null;
		optionalProbeGenItemId = null;
    }

    @Override
    public int getClassCode() {
            return( IGiKbGenItem.CLASS_CODE );
    }

    @Override
    public IGiKbGenItemHPKey getPKey() {
        return( pkey );
    }

    @Override
    public void setPKey( IGiKbGenItemHPKey pkey ) {
        if (pkey != null) {
            if (pkey instanceof GiKbJpaGenItemHPKey) {
                this.pkey = (GiKbJpaGenItemHPKey)pkey;
            }
            else {
                throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaGenItemHPKey");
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
    public long getRequiredCartridgeId() {
        return( pkey.getRequiredCartridgeId() );
    }

    @Override
    public void setRequiredCartridgeId( long requiredCartridgeId ) {
        pkey.setRequiredCartridgeId( requiredCartridgeId );
    }

    @Override
    public long getRequiredItemId() {
        return( pkey.getRequiredItemId() );
    }

    @Override
    public void setRequiredItemId( long requiredItemId ) {
        pkey.setRequiredItemId( requiredItemId );
    }

	@Override
	public short getRequiredRuleTypeId() {
		return(requiredRuleTypeId);
	}

	@Override
	public void setRequiredRuleTypeId( short value ) {
		if( value < IGiKbPubGenItem.RULETYPEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredRuleTypeId",
				1,
				"value",
				value,
				IGiKbPubGenItem.RULETYPEID_MIN_VALUE );
		}
		if( value > IGiKbPubGenItem.RULETYPEID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredRuleTypeId",
				1,
				"value",
				value,
				IGiKbPubGenItem.RULETYPEID_MAX_VALUE );
		}
		requiredRuleTypeId = value;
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
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredName = value;
	}

	@Override
	public short getRequiredToolSetId() {
		return(requiredToolSetId);
	}

	@Override
	public void setRequiredToolSetId( short value ) {
		if( value < IGiKbPubGenItem.TOOLSETID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredToolSetId",
				1,
				"value",
				value,
				IGiKbPubGenItem.TOOLSETID_MIN_VALUE );
		}
		if( value > IGiKbPubGenItem.TOOLSETID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredToolSetId",
				1,
				"value",
				value,
				IGiKbPubGenItem.TOOLSETID_MAX_VALUE );
		}
		requiredToolSetId = value;
	}

	@Override
	public Short getOptionalScopeDefId() {
		return(optionalScopeDefId);
	}

	@Override
	public void setOptionalScopeDefId( Short value ) {
		if( value < IGiKbPubGenItem.SCOPEDEFID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalScopeDefId",
				1,
				"value",
				value,
				IGiKbPubGenItem.SCOPEDEFID_MIN_VALUE );
		}
		if( value > IGiKbPubGenItem.SCOPEDEFID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalScopeDefId",
				1,
				"value",
				value,
				IGiKbPubGenItem.SCOPEDEFID_MAX_VALUE );
		}
		optionalScopeDefId = value;
	}

	@Override
	public short getRequiredGenDefId() {
		return(requiredGenDefId);
	}

	@Override
	public void setRequiredGenDefId( short value ) {
		if( value < IGiKbPubGenItem.GENDEFID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredGenDefId",
				1,
				"value",
				value,
				IGiKbPubGenItem.GENDEFID_MIN_VALUE );
		}
		if( value > IGiKbPubGenItem.GENDEFID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredGenDefId",
				1,
				"value",
				value,
				IGiKbPubGenItem.GENDEFID_MAX_VALUE );
		}
		requiredGenDefId = value;
	}

	@Override
	public Long getOptionalGelExecutableTenantId() {
		return(optionalGelExecutableTenantId);
	}

	@Override
	public void setOptionalGelExecutableTenantId( Long value ) {
		if( value < IGiKbPubGenItem.GELEXECUTABLETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalGelExecutableTenantId",
				1,
				"value",
				value,
				IGiKbPubGenItem.GELEXECUTABLETENANTID_MIN_VALUE );
		}
		optionalGelExecutableTenantId = value;
	}

	@Override
	public Long getOptionalGelExecutableGelCacheId() {
		return(optionalGelExecutableGelCacheId);
	}

	@Override
	public void setOptionalGelExecutableGelCacheId( Long value ) {
		if( value < IGiKbPubGenItem.GELEXECUTABLEGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalGelExecutableGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenItem.GELEXECUTABLEGELCACHEID_MIN_VALUE );
		}
		optionalGelExecutableGelCacheId = value;
	}

	@Override
	public Long getOptionalGelExecutableId() {
		return(optionalGelExecutableId);
	}

	@Override
	public void setOptionalGelExecutableId( Long value ) {
		if( value < IGiKbPubGenItem.GELEXECUTABLEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalGelExecutableId",
				1,
				"value",
				value,
				IGiKbPubGenItem.GELEXECUTABLEID_MIN_VALUE );
		}
		optionalGelExecutableId = value;
	}

	@Override
	public Long getOptionalProbeTenantId() {
		return(optionalProbeTenantId);
	}

	@Override
	public void setOptionalProbeTenantId( Long value ) {
		if( value < IGiKbPubGenItem.PROBETENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalProbeTenantId",
				1,
				"value",
				value,
				IGiKbPubGenItem.PROBETENANTID_MIN_VALUE );
		}
		optionalProbeTenantId = value;
	}

	@Override
	public Long getOptionalProbeCartridgeId() {
		return(optionalProbeCartridgeId);
	}

	@Override
	public void setOptionalProbeCartridgeId( Long value ) {
		if( value < IGiKbPubGenItem.PROBECARTRIDGEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalProbeCartridgeId",
				1,
				"value",
				value,
				IGiKbPubGenItem.PROBECARTRIDGEID_MIN_VALUE );
		}
		optionalProbeCartridgeId = value;
	}

	@Override
	public Long getOptionalProbeGenItemId() {
		return(optionalProbeGenItemId);
	}

	@Override
	public void setOptionalProbeGenItemId( Long value ) {
		if( value < IGiKbPubGenItem.PROBEGENITEMID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalProbeGenItemId",
				1,
				"value",
				value,
				IGiKbPubGenItem.PROBEGENITEMID_MIN_VALUE );
		}
		if( value > IGiKbPubGenItem.PROBEGENITEMID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalProbeGenItemId",
				1,
				"value",
				value,
				IGiKbPubGenItem.PROBEGENITEMID_MAX_VALUE );
		}
		optionalProbeGenItemId = value;
	}

    @Override
    public boolean equals( Object obj ) {
        if (obj == null) {
            return( false );
        }
        else if (obj instanceof IGiKbGenItem) {
            IGiKbGenItem rhs = (IGiKbGenItem)obj;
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

			if( getRequiredRuleTypeId() != rhs.getRequiredRuleTypeId() ) {
				return( false );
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
			if( getRequiredToolSetId() != rhs.getRequiredToolSetId() ) {
				return( false );
			}
			if( getOptionalScopeDefId() != null ) {
				if( rhs.getOptionalScopeDefId() != null ) {
					if( ! getOptionalScopeDefId().equals( rhs.getOptionalScopeDefId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( false );
				}
			}
			if( getRequiredGenDefId() != rhs.getRequiredGenDefId() ) {
				return( false );
			}
			if( getOptionalGelExecutableTenantId() != null ) {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					if( ! getOptionalGelExecutableTenantId().equals( rhs.getOptionalGelExecutableTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					if( ! getOptionalGelExecutableGelCacheId().equals( rhs.getOptionalGelExecutableGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				if( rhs.getOptionalGelExecutableId() != null ) {
					if( ! getOptionalGelExecutableId().equals( rhs.getOptionalGelExecutableId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeTenantId() != null ) {
				if( rhs.getOptionalProbeTenantId() != null ) {
					if( ! getOptionalProbeTenantId().equals( rhs.getOptionalProbeTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					if( ! getOptionalProbeCartridgeId().equals( rhs.getOptionalProbeCartridgeId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					if( ! getOptionalProbeGenItemId().equals( rhs.getOptionalProbeGenItemId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenItemH) {
            IGiKbGenItemH rhs = (IGiKbGenItemH)obj;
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

			if( getRequiredRuleTypeId() != rhs.getRequiredRuleTypeId() ) {
				return( false );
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
			if( getRequiredToolSetId() != rhs.getRequiredToolSetId() ) {
				return( false );
			}
			if( getOptionalScopeDefId() != null ) {
				if( rhs.getOptionalScopeDefId() != null ) {
					if( ! getOptionalScopeDefId().equals( rhs.getOptionalScopeDefId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( false );
				}
			}
			if( getRequiredGenDefId() != rhs.getRequiredGenDefId() ) {
				return( false );
			}
			if( getOptionalGelExecutableTenantId() != null ) {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					if( ! getOptionalGelExecutableTenantId().equals( rhs.getOptionalGelExecutableTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					if( ! getOptionalGelExecutableGelCacheId().equals( rhs.getOptionalGelExecutableGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				if( rhs.getOptionalGelExecutableId() != null ) {
					if( ! getOptionalGelExecutableId().equals( rhs.getOptionalGelExecutableId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeTenantId() != null ) {
				if( rhs.getOptionalProbeTenantId() != null ) {
					if( ! getOptionalProbeTenantId().equals( rhs.getOptionalProbeTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					if( ! getOptionalProbeCartridgeId().equals( rhs.getOptionalProbeCartridgeId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					if( ! getOptionalProbeGenItemId().equals( rhs.getOptionalProbeGenItemId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenItemHPKey) {
		IGiKbGenItemHPKey rhs = (IGiKbGenItemHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
			if( getRequiredItemId() != rhs.getRequiredItemId() ) {
				return( false );
			}
		return( true );
        }
        else if (obj instanceof IGiKbGenItemByTenantIdxKey) {
            IGiKbGenItemByTenantIdxKey rhs = (IGiKbGenItemByTenantIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenItemByCartIdxKey) {
            IGiKbGenItemByCartIdxKey rhs = (IGiKbGenItemByCartIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredCartridgeId() != rhs.getRequiredCartridgeId() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenItemByRuleTypeIdxKey) {
            IGiKbGenItemByRuleTypeIdxKey rhs = (IGiKbGenItemByRuleTypeIdxKey)obj;
			if( getRequiredRuleTypeId() != rhs.getRequiredRuleTypeId() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenItemByToolSetIdxKey) {
            IGiKbGenItemByToolSetIdxKey rhs = (IGiKbGenItemByToolSetIdxKey)obj;
			if( getRequiredToolSetId() != rhs.getRequiredToolSetId() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenItemByScopeIdxKey) {
            IGiKbGenItemByScopeIdxKey rhs = (IGiKbGenItemByScopeIdxKey)obj;
			if( getOptionalScopeDefId() != null ) {
				if( rhs.getOptionalScopeDefId() != null ) {
					if( ! getOptionalScopeDefId().equals( rhs.getOptionalScopeDefId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenItemByGenDefIdxKey) {
            IGiKbGenItemByGenDefIdxKey rhs = (IGiKbGenItemByGenDefIdxKey)obj;
			if( getRequiredGenDefId() != rhs.getRequiredGenDefId() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenItemByAltIdxKey) {
            IGiKbGenItemByAltIdxKey rhs = (IGiKbGenItemByAltIdxKey)obj;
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
			if( getRequiredToolSetId() != rhs.getRequiredToolSetId() ) {
				return( false );
			}
			if( getOptionalScopeDefId() != null ) {
				if( rhs.getOptionalScopeDefId() != null ) {
					if( ! getOptionalScopeDefId().equals( rhs.getOptionalScopeDefId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( false );
				}
			}
			if( getRequiredGenDefId() != rhs.getRequiredGenDefId() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenItemByGelExecIdxKey) {
            IGiKbGenItemByGelExecIdxKey rhs = (IGiKbGenItemByGelExecIdxKey)obj;
			if( getOptionalGelExecutableTenantId() != null ) {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					if( ! getOptionalGelExecutableTenantId().equals( rhs.getOptionalGelExecutableTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					if( ! getOptionalGelExecutableGelCacheId().equals( rhs.getOptionalGelExecutableGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				if( rhs.getOptionalGelExecutableId() != null ) {
					if( ! getOptionalGelExecutableId().equals( rhs.getOptionalGelExecutableId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenItemByProbeIdxKey) {
            IGiKbGenItemByProbeIdxKey rhs = (IGiKbGenItemByProbeIdxKey)obj;
			if( getOptionalProbeTenantId() != null ) {
				if( rhs.getOptionalProbeTenantId() != null ) {
					if( ! getOptionalProbeTenantId().equals( rhs.getOptionalProbeTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					if( ! getOptionalProbeCartridgeId().equals( rhs.getOptionalProbeCartridgeId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( false );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					if( ! getOptionalProbeGenItemId().equals( rhs.getOptionalProbeGenItemId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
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
		hashCode = ( hashCode * 0x10000 ) + getRequiredRuleTypeId();
		if( getRequiredName() != null ) {
			hashCode = hashCode + getRequiredName().hashCode();
		}
		hashCode = ( hashCode * 0x10000 ) + getRequiredToolSetId();
		if( getOptionalScopeDefId() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalScopeDefId();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		hashCode = ( hashCode * 0x10000 ) + getRequiredGenDefId();
		if( getOptionalGelExecutableTenantId() != null ) {
			hashCode = hashCode + getOptionalGelExecutableTenantId().hashCode();
		}
		if( getOptionalGelExecutableGelCacheId() != null ) {
			hashCode = hashCode + getOptionalGelExecutableGelCacheId().hashCode();
		}
		if( getOptionalGelExecutableId() != null ) {
			hashCode = hashCode + getOptionalGelExecutableId().hashCode();
		}
		if( getOptionalProbeTenantId() != null ) {
			hashCode = hashCode + getOptionalProbeTenantId().hashCode();
		}
		if( getOptionalProbeCartridgeId() != null ) {
			hashCode = hashCode + getOptionalProbeCartridgeId().hashCode();
		}
		if( getOptionalProbeGenItemId() != null ) {
			hashCode = hashCode + getOptionalProbeGenItemId().hashCode();
		}
        return( hashCode & 0x7fffffff );
    }

    @Override
    public int compareTo( Object obj ) {
        int cmp;
        if (obj == null) {
            return( 1 );
        }
        else if (obj instanceof IGiKbGenItem) {
		IGiKbGenItem rhs = (IGiKbGenItem)obj;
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
			if( getRequiredRuleTypeId() < rhs.getRequiredRuleTypeId() ) {
				return( -1 );
			}
			else if( getRequiredRuleTypeId() > rhs.getRequiredRuleTypeId() ) {
				return( 1 );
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
			if( getRequiredToolSetId() < rhs.getRequiredToolSetId() ) {
				return( -1 );
			}
			else if( getRequiredToolSetId() > rhs.getRequiredToolSetId() ) {
				return( 1 );
			}
			if( getOptionalScopeDefId() != null ) {
				Short lhsScopeDefId = getOptionalScopeDefId();
				if( rhs.getOptionalScopeDefId() != null ) {
					Short rhsScopeDefId = rhs.getOptionalScopeDefId();
					cmp = lhsScopeDefId.compareTo( rhsScopeDefId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredGenDefId() < rhs.getRequiredGenDefId() ) {
				return( -1 );
			}
			else if( getRequiredGenDefId() > rhs.getRequiredGenDefId() ) {
				return( 1 );
			}
			if( getOptionalGelExecutableTenantId() != null ) {
				Long lhsGelExecutableTenantId = getOptionalGelExecutableTenantId();
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					Long rhsGelExecutableTenantId = rhs.getOptionalGelExecutableTenantId();
					cmp = lhsGelExecutableTenantId.compareTo( rhsGelExecutableTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				Long lhsGelExecutableGelCacheId = getOptionalGelExecutableGelCacheId();
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					Long rhsGelExecutableGelCacheId = rhs.getOptionalGelExecutableGelCacheId();
					cmp = lhsGelExecutableGelCacheId.compareTo( rhsGelExecutableGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				Long lhsGelExecutableId = getOptionalGelExecutableId();
				if( rhs.getOptionalGelExecutableId() != null ) {
					Long rhsGelExecutableId = rhs.getOptionalGelExecutableId();
					cmp = lhsGelExecutableId.compareTo( rhsGelExecutableId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeTenantId() != null ) {
				Long lhsProbeTenantId = getOptionalProbeTenantId();
				if( rhs.getOptionalProbeTenantId() != null ) {
					Long rhsProbeTenantId = rhs.getOptionalProbeTenantId();
					cmp = lhsProbeTenantId.compareTo( rhsProbeTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				Long lhsProbeCartridgeId = getOptionalProbeCartridgeId();
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					Long rhsProbeCartridgeId = rhs.getOptionalProbeCartridgeId();
					cmp = lhsProbeCartridgeId.compareTo( rhsProbeCartridgeId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				Long lhsProbeGenItemId = getOptionalProbeGenItemId();
				if( rhs.getOptionalProbeGenItemId() != null ) {
					Long rhsProbeGenItemId = rhs.getOptionalProbeGenItemId();
					cmp = lhsProbeGenItemId.compareTo( rhsProbeGenItemId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					return( -1 );
				}
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGenItemHPKey) {
        if (getPKey() != null) {
            return( getPKey().compareTo( obj ));
        }
        else {
            return( -1 );
        }
        }
        else if (obj instanceof IGiKbGenItemH) {
		IGiKbGenItemH rhs = (IGiKbGenItemH)obj;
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
			if( getRequiredRuleTypeId() < rhs.getRequiredRuleTypeId() ) {
				return( -1 );
			}
			else if( getRequiredRuleTypeId() > rhs.getRequiredRuleTypeId() ) {
				return( 1 );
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
			if( getRequiredToolSetId() < rhs.getRequiredToolSetId() ) {
				return( -1 );
			}
			else if( getRequiredToolSetId() > rhs.getRequiredToolSetId() ) {
				return( 1 );
			}
			if( getOptionalScopeDefId() != null ) {
				Short lhsScopeDefId = getOptionalScopeDefId();
				if( rhs.getOptionalScopeDefId() != null ) {
					Short rhsScopeDefId = rhs.getOptionalScopeDefId();
					cmp = lhsScopeDefId.compareTo( rhsScopeDefId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredGenDefId() < rhs.getRequiredGenDefId() ) {
				return( -1 );
			}
			else if( getRequiredGenDefId() > rhs.getRequiredGenDefId() ) {
				return( 1 );
			}
			if( getOptionalGelExecutableTenantId() != null ) {
				Long lhsGelExecutableTenantId = getOptionalGelExecutableTenantId();
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					Long rhsGelExecutableTenantId = rhs.getOptionalGelExecutableTenantId();
					cmp = lhsGelExecutableTenantId.compareTo( rhsGelExecutableTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				Long lhsGelExecutableGelCacheId = getOptionalGelExecutableGelCacheId();
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					Long rhsGelExecutableGelCacheId = rhs.getOptionalGelExecutableGelCacheId();
					cmp = lhsGelExecutableGelCacheId.compareTo( rhsGelExecutableGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				Long lhsGelExecutableId = getOptionalGelExecutableId();
				if( rhs.getOptionalGelExecutableId() != null ) {
					Long rhsGelExecutableId = rhs.getOptionalGelExecutableId();
					cmp = lhsGelExecutableId.compareTo( rhsGelExecutableId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeTenantId() != null ) {
				Long lhsProbeTenantId = getOptionalProbeTenantId();
				if( rhs.getOptionalProbeTenantId() != null ) {
					Long rhsProbeTenantId = rhs.getOptionalProbeTenantId();
					cmp = lhsProbeTenantId.compareTo( rhsProbeTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				Long lhsProbeCartridgeId = getOptionalProbeCartridgeId();
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					Long rhsProbeCartridgeId = rhs.getOptionalProbeCartridgeId();
					cmp = lhsProbeCartridgeId.compareTo( rhsProbeCartridgeId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				Long lhsProbeGenItemId = getOptionalProbeGenItemId();
				if( rhs.getOptionalProbeGenItemId() != null ) {
					Long rhsProbeGenItemId = rhs.getOptionalProbeGenItemId();
					cmp = lhsProbeGenItemId.compareTo( rhsProbeGenItemId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					return( -1 );
				}
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGenItemByTenantIdxKey ) {
            IGiKbGenItemByTenantIdxKey rhs = (IGiKbGenItemByTenantIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGenItemByCartIdxKey ) {
            IGiKbGenItemByCartIdxKey rhs = (IGiKbGenItemByCartIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredCartridgeId() < rhs.getRequiredCartridgeId() ) {
				return( -1 );
			}
			else if( getRequiredCartridgeId() > rhs.getRequiredCartridgeId() ) {
				return( 1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGenItemByRuleTypeIdxKey ) {
            IGiKbGenItemByRuleTypeIdxKey rhs = (IGiKbGenItemByRuleTypeIdxKey)obj;
			if( getRequiredRuleTypeId() < rhs.getRequiredRuleTypeId() ) {
				return( -1 );
			}
			else if( getRequiredRuleTypeId() > rhs.getRequiredRuleTypeId() ) {
				return( 1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGenItemByToolSetIdxKey ) {
            IGiKbGenItemByToolSetIdxKey rhs = (IGiKbGenItemByToolSetIdxKey)obj;
			if( getRequiredToolSetId() < rhs.getRequiredToolSetId() ) {
				return( -1 );
			}
			else if( getRequiredToolSetId() > rhs.getRequiredToolSetId() ) {
				return( 1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGenItemByScopeIdxKey ) {
            IGiKbGenItemByScopeIdxKey rhs = (IGiKbGenItemByScopeIdxKey)obj;
			if( getOptionalScopeDefId() != null ) {
				Short lhsScopeDefId = getOptionalScopeDefId();
				if( rhs.getOptionalScopeDefId() != null ) {
					Short rhsScopeDefId = rhs.getOptionalScopeDefId();
					cmp = lhsScopeDefId.compareTo( rhsScopeDefId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( -1 );
				}
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGenItemByGenDefIdxKey ) {
            IGiKbGenItemByGenDefIdxKey rhs = (IGiKbGenItemByGenDefIdxKey)obj;
			if( getRequiredGenDefId() < rhs.getRequiredGenDefId() ) {
				return( -1 );
			}
			else if( getRequiredGenDefId() > rhs.getRequiredGenDefId() ) {
				return( 1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGenItemByAltIdxKey ) {
            IGiKbGenItemByAltIdxKey rhs = (IGiKbGenItemByAltIdxKey)obj;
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
			if( getRequiredToolSetId() < rhs.getRequiredToolSetId() ) {
				return( -1 );
			}
			else if( getRequiredToolSetId() > rhs.getRequiredToolSetId() ) {
				return( 1 );
			}
			if( getOptionalScopeDefId() != null ) {
				Short lhsScopeDefId = getOptionalScopeDefId();
				if( rhs.getOptionalScopeDefId() != null ) {
					Short rhsScopeDefId = rhs.getOptionalScopeDefId();
					cmp = lhsScopeDefId.compareTo( rhsScopeDefId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalScopeDefId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredGenDefId() < rhs.getRequiredGenDefId() ) {
				return( -1 );
			}
			else if( getRequiredGenDefId() > rhs.getRequiredGenDefId() ) {
				return( 1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGenItemByGelExecIdxKey ) {
            IGiKbGenItemByGelExecIdxKey rhs = (IGiKbGenItemByGelExecIdxKey)obj;
			if( getOptionalGelExecutableTenantId() != null ) {
				Long lhsGelExecutableTenantId = getOptionalGelExecutableTenantId();
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					Long rhsGelExecutableTenantId = rhs.getOptionalGelExecutableTenantId();
					cmp = lhsGelExecutableTenantId.compareTo( rhsGelExecutableTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableGelCacheId() != null ) {
				Long lhsGelExecutableGelCacheId = getOptionalGelExecutableGelCacheId();
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					Long rhsGelExecutableGelCacheId = rhs.getOptionalGelExecutableGelCacheId();
					cmp = lhsGelExecutableGelCacheId.compareTo( rhsGelExecutableGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalGelExecutableId() != null ) {
				Long lhsGelExecutableId = getOptionalGelExecutableId();
				if( rhs.getOptionalGelExecutableId() != null ) {
					Long rhsGelExecutableId = rhs.getOptionalGelExecutableId();
					cmp = lhsGelExecutableId.compareTo( rhsGelExecutableId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalGelExecutableId() != null ) {
					return( -1 );
				}
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGenItemByProbeIdxKey ) {
            IGiKbGenItemByProbeIdxKey rhs = (IGiKbGenItemByProbeIdxKey)obj;
			if( getOptionalProbeTenantId() != null ) {
				Long lhsProbeTenantId = getOptionalProbeTenantId();
				if( rhs.getOptionalProbeTenantId() != null ) {
					Long rhsProbeTenantId = rhs.getOptionalProbeTenantId();
					cmp = lhsProbeTenantId.compareTo( rhsProbeTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeCartridgeId() != null ) {
				Long lhsProbeCartridgeId = getOptionalProbeCartridgeId();
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					Long rhsProbeCartridgeId = rhs.getOptionalProbeCartridgeId();
					cmp = lhsProbeCartridgeId.compareTo( rhsProbeCartridgeId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeCartridgeId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalProbeGenItemId() != null ) {
				Long lhsProbeGenItemId = getOptionalProbeGenItemId();
				if( rhs.getOptionalProbeGenItemId() != null ) {
					Long rhsProbeGenItemId = rhs.getOptionalProbeGenItemId();
					cmp = lhsProbeGenItemId.compareTo( rhsProbeGenItemId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalProbeGenItemId() != null ) {
					return( -1 );
				}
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
    public void set( IGiKbGenItem src ) {
		setGenItem( src );
    }

	@Override
    public void setGenItem( IGiKbGenItem src ) {
		setRequiredTenantId( src.getRequiredTenantId() );
		setRequiredCartridgeId( src.getRequiredCartridgeId() );
		setRequiredItemId( src.getRequiredItemId() );
		setRequiredRuleTypeId( src.getRequiredRuleTypeId() );
		setRequiredName( src.getRequiredName() );
		setRequiredToolSetId( src.getRequiredToolSetId() );
		setOptionalScopeDefId( src.getOptionalScopeDefId() );
		setRequiredGenDefId( src.getRequiredGenDefId() );
		setOptionalGelExecutableTenantId( src.getOptionalGelExecutableTenantId() );
		setOptionalGelExecutableGelCacheId( src.getOptionalGelExecutableGelCacheId() );
		setOptionalGelExecutableId( src.getOptionalGelExecutableId() );
		setOptionalProbeTenantId( src.getOptionalProbeTenantId() );
		setOptionalProbeCartridgeId( src.getOptionalProbeCartridgeId() );
		setOptionalProbeGenItemId( src.getOptionalProbeGenItemId() );
		setRequiredRevision( src.getRequiredRevision() );
    }

	@Override
    public void set( IGiKbGenItemH src ) {
		setGenItem( src );
    }

	@Override
    public void setGenItem( IGiKbGenItemH src ) {
		setRequiredTenantId( src.getRequiredTenantId() );
		setRequiredCartridgeId( src.getRequiredCartridgeId() );
		setRequiredItemId( src.getRequiredItemId() );
		setRequiredRuleTypeId( src.getRequiredRuleTypeId() );
		setRequiredName( src.getRequiredName() );
		setRequiredToolSetId( src.getRequiredToolSetId() );
		setOptionalScopeDefId( src.getOptionalScopeDefId() );
		setRequiredGenDefId( src.getRequiredGenDefId() );
		setOptionalGelExecutableTenantId( src.getOptionalGelExecutableTenantId() );
		setOptionalGelExecutableGelCacheId( src.getOptionalGelExecutableGelCacheId() );
		setOptionalGelExecutableId( src.getOptionalGelExecutableId() );
		setOptionalProbeTenantId( src.getOptionalProbeTenantId() );
		setOptionalProbeCartridgeId( src.getOptionalProbeCartridgeId() );
		setOptionalProbeGenItemId( src.getOptionalProbeGenItemId() );
		setRequiredRevision( src.getRequiredRevision() );
    }

    public String getXmlAttrFragment() {
        String ret = pkey.getXmlAttrFragment()
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredRuleTypeId=" + "\"" + Short.toString( getRequiredRuleTypeId() ) + "\""
			+ " RequiredName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredName() ) + "\""
			+ " RequiredToolSetId=" + "\"" + Short.toString( getRequiredToolSetId() ) + "\""
			+ " OptionalScopeDefId=" + ( ( getOptionalScopeDefId() == null ) ? "null" : "\"" + getOptionalScopeDefId().toString() + "\"" )
			+ " RequiredGenDefId=" + "\"" + Short.toString( getRequiredGenDefId() ) + "\""
			+ " OptionalGelExecutableTenantId=" + ( ( getOptionalGelExecutableTenantId() == null ) ? "null" : "\"" + getOptionalGelExecutableTenantId().toString() + "\"" )
			+ " OptionalGelExecutableGelCacheId=" + ( ( getOptionalGelExecutableGelCacheId() == null ) ? "null" : "\"" + getOptionalGelExecutableGelCacheId().toString() + "\"" )
			+ " OptionalGelExecutableId=" + ( ( getOptionalGelExecutableId() == null ) ? "null" : "\"" + getOptionalGelExecutableId().toString() + "\"" )
			+ " OptionalProbeTenantId=" + ( ( getOptionalProbeTenantId() == null ) ? "null" : "\"" + getOptionalProbeTenantId().toString() + "\"" )
			+ " OptionalProbeCartridgeId=" + ( ( getOptionalProbeCartridgeId() == null ) ? "null" : "\"" + getOptionalProbeCartridgeId().toString() + "\"" )
			+ " OptionalProbeGenItemId=" + ( ( getOptionalProbeGenItemId() == null ) ? "null" : "\"" + getOptionalProbeGenItemId().toString() + "\"" );
        return( ret );
    }

    public String toString() {
        String ret = "<GiKbJpaGenItemH" + getXmlAttrFragment() + "/>";
        return( ret );
    }
}
