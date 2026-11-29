// Description: Java 25 JPA implementation of a GenRule by BodyIdx index key object.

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

public class GiKbJpaGenRuleByBodyIdxKey
	implements IGiKbGenRuleByBodyIdxKey, Comparable<Object>, Serializable
{
	protected Long optionalBodyTenantId;
	protected Long optionalBodyGelCacheId;
	protected Long optionalBodyGelId;
	public GiKbJpaGenRuleByBodyIdxKey() {
		optionalBodyTenantId = null;
		optionalBodyGelCacheId = null;
		optionalBodyGelId = null;
	}

	@Override
	public Long getOptionalBodyTenantId() {
		return(optionalBodyTenantId);
	}

	@Override
	public void setOptionalBodyTenantId( Long value ) {
		if( value < IGiKbPubGenRule.BODYTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBodyTenantId",
				1,
				"value",
				value,
				IGiKbPubGenRule.BODYTENANTID_MIN_VALUE );
		}
		optionalBodyTenantId = value;
	}

	@Override
	public Long getOptionalBodyGelCacheId() {
		return(optionalBodyGelCacheId);
	}

	@Override
	public void setOptionalBodyGelCacheId( Long value ) {
		if( value < IGiKbPubGenRule.BODYGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBodyGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGenRule.BODYGELCACHEID_MIN_VALUE );
		}
		optionalBodyGelCacheId = value;
	}

	@Override
	public Long getOptionalBodyGelId() {
		return(optionalBodyGelId);
	}

	@Override
	public void setOptionalBodyGelId( Long value ) {
		if( value < IGiKbPubGenRule.BODYGELID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalBodyGelId",
				1,
				"value",
				value,
				IGiKbPubGenRule.BODYGELID_MIN_VALUE );
		}
		optionalBodyGelId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGenRuleByBodyIdxKey) {
			IGiKbGenRuleByBodyIdxKey rhs = (IGiKbGenRuleByBodyIdxKey)obj;
			if( getOptionalBodyTenantId() != null ) {
				if( rhs.getOptionalBodyTenantId() != null ) {
					if( ! getOptionalBodyTenantId().equals( rhs.getOptionalBodyTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					if( ! getOptionalBodyGelCacheId().equals( rhs.getOptionalBodyGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				if( rhs.getOptionalBodyGelId() != null ) {
					if( ! getOptionalBodyGelId().equals( rhs.getOptionalBodyGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenRule) {
			IGiKbGenRule rhs = (IGiKbGenRule)obj;
			if( getOptionalBodyTenantId() != null ) {
				if( rhs.getOptionalBodyTenantId() != null ) {
					if( ! getOptionalBodyTenantId().equals( rhs.getOptionalBodyTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					if( ! getOptionalBodyGelCacheId().equals( rhs.getOptionalBodyGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				if( rhs.getOptionalBodyGelId() != null ) {
					if( ! getOptionalBodyGelId().equals( rhs.getOptionalBodyGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbGenRuleH) {
			IGiKbGenRuleH rhs = (IGiKbGenRuleH)obj;
			if( getOptionalBodyTenantId() != null ) {
				if( rhs.getOptionalBodyTenantId() != null ) {
					if( ! getOptionalBodyTenantId().equals( rhs.getOptionalBodyTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					if( ! getOptionalBodyGelCacheId().equals( rhs.getOptionalBodyGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				if( rhs.getOptionalBodyGelId() != null ) {
					if( ! getOptionalBodyGelId().equals( rhs.getOptionalBodyGelId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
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
		if( getOptionalBodyTenantId() != null ) {
			hashCode = hashCode + getOptionalBodyTenantId().hashCode();
		}
		if( getOptionalBodyGelCacheId() != null ) {
			hashCode = hashCode + getOptionalBodyGelCacheId().hashCode();
		}
		if( getOptionalBodyGelId() != null ) {
			hashCode = hashCode + getOptionalBodyGelId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGenRuleByBodyIdxKey) {
			IGiKbGenRuleByBodyIdxKey rhs = (IGiKbGenRuleByBodyIdxKey)obj;
			if( getOptionalBodyTenantId() != null ) {
				Long lhsBodyTenantId = getOptionalBodyTenantId();
				if( rhs.getOptionalBodyTenantId() != null ) {
					Long rhsBodyTenantId = rhs.getOptionalBodyTenantId();
					cmp = lhsBodyTenantId.compareTo( rhsBodyTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				Long lhsBodyGelCacheId = getOptionalBodyGelCacheId();
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					Long rhsBodyGelCacheId = rhs.getOptionalBodyGelCacheId();
					cmp = lhsBodyGelCacheId.compareTo( rhsBodyGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				Long lhsBodyGelId = getOptionalBodyGelId();
				if( rhs.getOptionalBodyGelId() != null ) {
					Long rhsBodyGelId = rhs.getOptionalBodyGelId();
					cmp = lhsBodyGelId.compareTo( rhsBodyGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenRule) {
			IGiKbGenRule rhs = (IGiKbGenRule)obj;
			if( getOptionalBodyTenantId() != null ) {
				Long lhsBodyTenantId = getOptionalBodyTenantId();
				if( rhs.getOptionalBodyTenantId() != null ) {
					Long rhsBodyTenantId = rhs.getOptionalBodyTenantId();
					cmp = lhsBodyTenantId.compareTo( rhsBodyTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				Long lhsBodyGelCacheId = getOptionalBodyGelCacheId();
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					Long rhsBodyGelCacheId = rhs.getOptionalBodyGelCacheId();
					cmp = lhsBodyGelCacheId.compareTo( rhsBodyGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				Long lhsBodyGelId = getOptionalBodyGelId();
				if( rhs.getOptionalBodyGelId() != null ) {
					Long rhsBodyGelId = rhs.getOptionalBodyGelId();
					cmp = lhsBodyGelId.compareTo( rhsBodyGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbGenRuleH) {
			IGiKbGenRuleH rhs = (IGiKbGenRuleH)obj;
			if( getOptionalBodyTenantId() != null ) {
				Long lhsBodyTenantId = getOptionalBodyTenantId();
				if( rhs.getOptionalBodyTenantId() != null ) {
					Long rhsBodyTenantId = rhs.getOptionalBodyTenantId();
					cmp = lhsBodyTenantId.compareTo( rhsBodyTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelCacheId() != null ) {
				Long lhsBodyGelCacheId = getOptionalBodyGelCacheId();
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					Long rhsBodyGelCacheId = rhs.getOptionalBodyGelCacheId();
					cmp = lhsBodyGelCacheId.compareTo( rhsBodyGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalBodyGelId() != null ) {
				Long lhsBodyGelId = getOptionalBodyGelId();
				if( rhs.getOptionalBodyGelId() != null ) {
					Long rhsBodyGelId = rhs.getOptionalBodyGelId();
					cmp = lhsBodyGelId.compareTo( rhsBodyGelId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalBodyGelId() != null ) {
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
				"IGiKbGenRuleByBodyIdxKey, IGiKbGenRule, IGiKbGenRuleH");
		}
	}

	public String getXmlAttrFragment() {
		String ret = "" 
			+ " OptionalBodyTenantId=" + ( ( getOptionalBodyTenantId() == null ) ? "null" : "\"" + getOptionalBodyTenantId().toString() + "\"" )
			+ " OptionalBodyGelCacheId=" + ( ( getOptionalBodyGelCacheId() == null ) ? "null" : "\"" + getOptionalBodyGelCacheId().toString() + "\"" )
			+ " OptionalBodyGelId=" + ( ( getOptionalBodyGelId() == null ) ? "null" : "\"" + getOptionalBodyGelId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbGenRuleByBodyIdxKey" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
