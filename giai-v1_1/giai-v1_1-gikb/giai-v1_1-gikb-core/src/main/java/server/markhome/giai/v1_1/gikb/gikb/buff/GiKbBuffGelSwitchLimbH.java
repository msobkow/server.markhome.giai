// Description: Java 25 implementation of a GelSwitchLimb history buffer object

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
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

public class GiKbBuffGelSwitchLimbH
    implements IGiKbGelSwitchLimbH, Comparable<Object>, Serializable
{
    protected GiKbBuffGelSwitchLimbHPKey pkey;
	protected String requiredLimbExpansion;

    public GiKbBuffGelSwitchLimbH() {
            // The primary key member attributes are initialized on construction
            pkey = new GiKbBuffGelSwitchLimbHPKey();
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
            if (pkey instanceof GiKbBuffGelSwitchLimbHPKey) {
                this.pkey = (GiKbBuffGelSwitchLimbHPKey)pkey;
            }
            else {
                throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbBuffGelSwitchLimbHPKey");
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
		if( value < IGiKbPubGelSwitchLimb.TENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredTenantId",
				1,
				"value",
				value,
				IGiKbPubGelSwitchLimb.TENANTID_MIN_VALUE );
		}
		getPKey().setRequiredTenantId(value);
	}

	@Override
	public long getRequiredGelCacheId() {
		return(getPKey().getRequiredGelCacheId());
	}

	@Override
	public void setRequiredGelCacheId( long value ) {
		if( value < IGiKbPubGelSwitchLimb.GELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelSwitchLimb.GELCACHEID_MIN_VALUE );
		}
		getPKey().setRequiredGelCacheId(value);
	}

	@Override
	public long getRequiredGelInstId() {
		return(getPKey().getRequiredGelInstId());
	}

	@Override
	public void setRequiredGelInstId( long value ) {
		if( value < IGiKbPubGelSwitchLimb.GELINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredGelInstId",
				1,
				"value",
				value,
				IGiKbPubGelSwitchLimb.GELINSTID_MIN_VALUE );
		}
		getPKey().setRequiredGelInstId(value);
	}

	@Override
	public String getRequiredLimbName() {
		return(getPKey().getRequiredLimbName());
	}

	public void setRequiredLimbName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredLimbName",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredLimbName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		getPKey().setRequiredLimbName(value);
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
        String ret = "<GiKbBuffGelSwitchLimbH" + getXmlAttrFragment() + "/>";
        return( ret );
    }
}
