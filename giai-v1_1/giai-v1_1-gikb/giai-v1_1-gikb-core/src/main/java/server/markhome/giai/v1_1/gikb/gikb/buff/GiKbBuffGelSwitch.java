// Description: Java 25 implementation of a GelSwitch buffer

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

public class GiKbBuffGelSwitch
	extends GiKbBuffGelInstruction
	implements IGiKbGelSwitch
{
	protected String requiredValueExpansion;
	protected String optionalNilExpansion;
	protected String optionalEmptyExpansion;
	protected String requiredDefaultExpansion;

	public GiKbBuffGelSwitch() {
		super();
		requiredValueExpansion = IGiKbPubGelSwitch.VALUEEXPANSION_INIT_VALUE;
		optionalNilExpansion = null;
		optionalEmptyExpansion = null;
		requiredDefaultExpansion = IGiKbPubGelSwitch.DEFAULTEXPANSION_INIT_VALUE;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGelSwitch.CLASS_CODE );
	}

	@Override
	public List<IGiKbGelSwitchLimb> getOptionalChildrenSwitchLimb() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenSwitchLimb", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelSwitchLimbTable targetTable = targetBackingGiKb.getTableGelSwitchLimb();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenSwitchLimb", 0, "IGiKbSchema.getBackingGiKb().getTableGelSwitchLimb()");
		}
		IGiKbGelSwitchLimb[] targetArr = targetTable.readDerivedBySwitchIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId(), getRequiredGelCacheId(), getRequiredGelInstId());
		if( targetArr != null ) {
			List<IGiKbGelSwitchLimb> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbGelSwitchLimb> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbGelSwitchLimb> getOptionalChildrenSwitchLimb() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenSwitchLimb", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelSwitchLimbTable targetTable = targetBackingGiKb.getTableGelSwitchLimb();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenSwitchLimb", 0, "IGiKbSchema.getBackingGiKb().getTableGelSwitchLimb()");
		}
		IGiKbGelSwitchLimb[] targetArr = targetTable.readDerivedBySwitchIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId(), getRequiredGelCacheId(), getRequiredGelInstId());
		if( targetArr != null ) {
			List<IGiKbGelSwitchLimb> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbGelSwitchLimb> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbGelSwitchLimb> getOptionalChildrenSwitchLimb() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenSwitchLimb", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelSwitchLimbTable targetTable = targetBackingGiKb.getTableGelSwitchLimb();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenSwitchLimb", 0, "IGiKbSchema.getBackingGiKb().getTableGelSwitchLimb()");
		}
		IGiKbPubGelSwitchLimb[] targetArr = targetTable.readDerivedBySwitchIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId(), getRequiredGelCacheId(), getRequiredGelInstId());
		if( targetArr != null ) {
			List<IGiKbPubGelSwitchLimb> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbPubGelSwitchLimb> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public String getRequiredValueExpansion() {
		return(requiredValueExpansion);
	}

	public void setRequiredValueExpansion( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredValueExpansion",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredValueExpansion",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredValueExpansion = value;
	}

	@Override
	public String getOptionalNilExpansion() {
		return(optionalNilExpansion);
	}

	public void setOptionalNilExpansion( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalNilExpansion",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalNilExpansion = value;
	}

	@Override
	public String getOptionalEmptyExpansion() {
		return(optionalEmptyExpansion);
	}

	public void setOptionalEmptyExpansion( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalEmptyExpansion",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalEmptyExpansion = value;
	}

	@Override
	public String getRequiredDefaultExpansion() {
		return(requiredDefaultExpansion);
	}

	public void setRequiredDefaultExpansion( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredDefaultExpansion",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredDefaultExpansion",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredDefaultExpansion = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbGelSwitch rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredValueExpansion() != null ) {
				if( rhs.getRequiredValueExpansion() != null ) {
					if( ! getRequiredValueExpansion().equals( rhs.getRequiredValueExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredValueExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					if( ! getOptionalNilExpansion().equals( rhs.getOptionalNilExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					if( ! getOptionalEmptyExpansion().equals( rhs.getOptionalEmptyExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( false );
				}
			}
			if( getRequiredDefaultExpansion() != null ) {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					if( ! getRequiredDefaultExpansion().equals( rhs.getRequiredDefaultExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelSwitchH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredValueExpansion() != null ) {
				if( rhs.getRequiredValueExpansion() != null ) {
					if( ! getRequiredValueExpansion().equals( rhs.getRequiredValueExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredValueExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					if( ! getOptionalNilExpansion().equals( rhs.getOptionalNilExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					if( ! getOptionalEmptyExpansion().equals( rhs.getOptionalEmptyExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( false );
				}
			}
			if( getRequiredDefaultExpansion() != null ) {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					if( ! getRequiredDefaultExpansion().equals( rhs.getRequiredDefaultExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelInstructionHPKey ) {
			IGiKbGelInstructionHPKey rhs = (IGiKbGelInstructionHPKey)obj;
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
		else if( obj instanceof IGiKbProtGelSwitch rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredValueExpansion() != null ) {
				if( rhs.getRequiredValueExpansion() != null ) {
					if( ! getRequiredValueExpansion().equals( rhs.getRequiredValueExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredValueExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					if( ! getOptionalNilExpansion().equals( rhs.getOptionalNilExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					if( ! getOptionalEmptyExpansion().equals( rhs.getOptionalEmptyExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( false );
				}
			}
			if( getRequiredDefaultExpansion() != null ) {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					if( ! getRequiredDefaultExpansion().equals( rhs.getRequiredDefaultExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSwitchH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredValueExpansion() != null ) {
				if( rhs.getRequiredValueExpansion() != null ) {
					if( ! getRequiredValueExpansion().equals( rhs.getRequiredValueExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredValueExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					if( ! getOptionalNilExpansion().equals( rhs.getOptionalNilExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					if( ! getOptionalEmptyExpansion().equals( rhs.getOptionalEmptyExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( false );
				}
			}
			if( getRequiredDefaultExpansion() != null ) {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					if( ! getRequiredDefaultExpansion().equals( rhs.getRequiredDefaultExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelInstructionHPKey rhs ) {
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
		else if( obj instanceof IGiKbPubGelSwitch rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredValueExpansion() != null ) {
				if( rhs.getRequiredValueExpansion() != null ) {
					if( ! getRequiredValueExpansion().equals( rhs.getRequiredValueExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredValueExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					if( ! getOptionalNilExpansion().equals( rhs.getOptionalNilExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					if( ! getOptionalEmptyExpansion().equals( rhs.getOptionalEmptyExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( false );
				}
			}
			if( getRequiredDefaultExpansion() != null ) {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					if( ! getRequiredDefaultExpansion().equals( rhs.getRequiredDefaultExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelSwitchH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getRequiredValueExpansion() != null ) {
				if( rhs.getRequiredValueExpansion() != null ) {
					if( ! getRequiredValueExpansion().equals( rhs.getRequiredValueExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredValueExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					if( ! getOptionalNilExpansion().equals( rhs.getOptionalNilExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( false );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					if( ! getOptionalEmptyExpansion().equals( rhs.getOptionalEmptyExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( false );
				}
			}
			if( getRequiredDefaultExpansion() != null ) {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					if( ! getRequiredDefaultExpansion().equals( rhs.getRequiredDefaultExpansion() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredDefaultExpansion() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelInstructionHPKey rhs ) {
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
			boolean retval = super.equals( obj );
			return( retval );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = super.hashCode();
		if( getRequiredValueExpansion() != null ) {
			hashCode = hashCode + getRequiredValueExpansion().hashCode();
		}
		if( getOptionalNilExpansion() != null ) {
			hashCode = hashCode + getOptionalNilExpansion().hashCode();
		}
		if( getOptionalEmptyExpansion() != null ) {
			hashCode = hashCode + getOptionalEmptyExpansion().hashCode();
		}
		if( getRequiredDefaultExpansion() != null ) {
			hashCode = hashCode + getRequiredDefaultExpansion().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbGelSwitch rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredValueExpansion() != null) {
				if (rhs.getRequiredValueExpansion() != null) {
					cmp = getRequiredValueExpansion().compareTo( rhs.getRequiredValueExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredValueExpansion() != null) {
				return( -1 );
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					cmp = getOptionalNilExpansion().compareTo( rhs.getOptionalNilExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( -1 );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					cmp = getOptionalEmptyExpansion().compareTo( rhs.getOptionalEmptyExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( -1 );
				}
			}
			if (getRequiredDefaultExpansion() != null) {
				if (rhs.getRequiredDefaultExpansion() != null) {
					cmp = getRequiredDefaultExpansion().compareTo( rhs.getRequiredDefaultExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDefaultExpansion() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelInstructionHPKey rhs ) {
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
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelSwitchH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredValueExpansion() != null) {
				if (rhs.getRequiredValueExpansion() != null) {
					cmp = getRequiredValueExpansion().compareTo( rhs.getRequiredValueExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredValueExpansion() != null) {
				return( -1 );
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					cmp = getOptionalNilExpansion().compareTo( rhs.getOptionalNilExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( -1 );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					cmp = getOptionalEmptyExpansion().compareTo( rhs.getOptionalEmptyExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( -1 );
				}
			}
			if (getRequiredDefaultExpansion() != null) {
				if (rhs.getRequiredDefaultExpansion() != null) {
					cmp = getRequiredDefaultExpansion().compareTo( rhs.getRequiredDefaultExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDefaultExpansion() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSwitch rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredValueExpansion() != null) {
				if (rhs.getRequiredValueExpansion() != null) {
					cmp = getRequiredValueExpansion().compareTo( rhs.getRequiredValueExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredValueExpansion() != null) {
				return( -1 );
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					cmp = getOptionalNilExpansion().compareTo( rhs.getOptionalNilExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( -1 );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					cmp = getOptionalEmptyExpansion().compareTo( rhs.getOptionalEmptyExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( -1 );
				}
			}
			if (getRequiredDefaultExpansion() != null) {
				if (rhs.getRequiredDefaultExpansion() != null) {
					cmp = getRequiredDefaultExpansion().compareTo( rhs.getRequiredDefaultExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDefaultExpansion() != null) {
				return( -1 );
			}
			return( 0 );
 		}
		else if( obj instanceof IGiKbProtGelInstructionHPKey rhs ) {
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
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSwitchH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredValueExpansion() != null) {
				if (rhs.getRequiredValueExpansion() != null) {
					cmp = getRequiredValueExpansion().compareTo( rhs.getRequiredValueExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredValueExpansion() != null) {
				return( -1 );
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					cmp = getOptionalNilExpansion().compareTo( rhs.getOptionalNilExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( -1 );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					cmp = getOptionalEmptyExpansion().compareTo( rhs.getOptionalEmptyExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( -1 );
				}
			}
			if (getRequiredDefaultExpansion() != null) {
				if (rhs.getRequiredDefaultExpansion() != null) {
					cmp = getRequiredDefaultExpansion().compareTo( rhs.getRequiredDefaultExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDefaultExpansion() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSwitch rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredValueExpansion() != null) {
				if (rhs.getRequiredValueExpansion() != null) {
					cmp = getRequiredValueExpansion().compareTo( rhs.getRequiredValueExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredValueExpansion() != null) {
				return( -1 );
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					cmp = getOptionalNilExpansion().compareTo( rhs.getOptionalNilExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( -1 );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					cmp = getOptionalEmptyExpansion().compareTo( rhs.getOptionalEmptyExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( -1 );
				}
			}
			if (getRequiredDefaultExpansion() != null) {
				if (rhs.getRequiredDefaultExpansion() != null) {
					cmp = getRequiredDefaultExpansion().compareTo( rhs.getRequiredDefaultExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDefaultExpansion() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelInstructionHPKey rhs ) {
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
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSwitchH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if (getRequiredValueExpansion() != null) {
				if (rhs.getRequiredValueExpansion() != null) {
					cmp = getRequiredValueExpansion().compareTo( rhs.getRequiredValueExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredValueExpansion() != null) {
				return( -1 );
			}
			if( getOptionalNilExpansion() != null ) {
				if( rhs.getOptionalNilExpansion() != null ) {
					cmp = getOptionalNilExpansion().compareTo( rhs.getOptionalNilExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalNilExpansion() != null ) {
					return( -1 );
				}
			}
			if( getOptionalEmptyExpansion() != null ) {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					cmp = getOptionalEmptyExpansion().compareTo( rhs.getOptionalEmptyExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalEmptyExpansion() != null ) {
					return( -1 );
				}
			}
			if (getRequiredDefaultExpansion() != null) {
				if (rhs.getRequiredDefaultExpansion() != null) {
					cmp = getRequiredDefaultExpansion().compareTo( rhs.getRequiredDefaultExpansion() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredDefaultExpansion() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else {
			cmp = super.compareTo( obj );
			return( cmp );
		}
	}

	@Override
	public void set( IGiKbGelInstruction src ) {
		if( src instanceof GiKbBuffGelSwitch ) {
			setGelSwitch( (GiKbBuffGelSwitch)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbBuffGelSwitch" );
		}
	}

	@Override
	public void setGelSwitch( IGiKbGelSwitch src ) {
		super.setGelInstruction( src );
		setRequiredValueExpansion(src.getRequiredValueExpansion());
		setOptionalNilExpansion(src.getOptionalNilExpansion());
		setOptionalEmptyExpansion(src.getOptionalEmptyExpansion());
		setRequiredDefaultExpansion(src.getRequiredDefaultExpansion());
	}

	@Override
	public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelSwitchH ) {
			setGelSwitch( (IGiKbGelSwitchH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelSwitchH" );
		}
	}

	@Override
	public void setGelSwitch( IGiKbGelSwitchH src ) {
		super.setGelInstruction( src );
		setRequiredValueExpansion(src.getRequiredValueExpansion());
		setOptionalNilExpansion(src.getOptionalNilExpansion());
		setOptionalEmptyExpansion(src.getOptionalEmptyExpansion());
		setRequiredDefaultExpansion(src.getRequiredDefaultExpansion());
	}

	@Override
	public void set( IGiKbProtGelInstruction src ) {
		if( src instanceof GiKbProtBuffGelSwitch ) {
			setGelSwitch( (GiKbProtBuffGelSwitch)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbProtBuffGelSwitch" );
		}
	}

	@Override
	public void setGelSwitch( IGiKbProtGelSwitch src ) {
		super.setGelInstruction( src );
		setRequiredValueExpansion(src.getRequiredValueExpansion());
		setOptionalNilExpansion(src.getOptionalNilExpansion());
		setOptionalEmptyExpansion(src.getOptionalEmptyExpansion());
		setRequiredDefaultExpansion(src.getRequiredDefaultExpansion());
	}

	@Override
	public void set( IGiKbProtGelInstructionH src ) {
		if( src instanceof IGiKbProtGelSwitchH ) {
			setGelSwitch( (IGiKbProtGelSwitchH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbProtGelSwitchH" );
		}
	}

	@Override
	public void setGelSwitch( IGiKbProtGelSwitchH src ) {
		super.setGelInstruction( src );
		setRequiredValueExpansion(src.getRequiredValueExpansion());
		setOptionalNilExpansion(src.getOptionalNilExpansion());
		setOptionalEmptyExpansion(src.getOptionalEmptyExpansion());
		setRequiredDefaultExpansion(src.getRequiredDefaultExpansion());
	}

	@Override
	public void set( IGiKbPubGelInstruction src ) {
		if( src instanceof GiKbPubBuffGelSwitch ) {
			setGelSwitch( (GiKbPubBuffGelSwitch)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbPubBuffGelSwitch" );
		}
	}

	@Override
	public void setGelSwitch( IGiKbPubGelSwitch src ) {
		super.setGelInstruction( src );
		setRequiredValueExpansion(src.getRequiredValueExpansion());
		setOptionalNilExpansion(src.getOptionalNilExpansion());
		setOptionalEmptyExpansion(src.getOptionalEmptyExpansion());
		setRequiredDefaultExpansion(src.getRequiredDefaultExpansion());
	}

	@Override
	public void set( IGiKbPubGelInstructionH src ) {
		if( src instanceof IGiKbPubGelSwitchH ) {
			setGelSwitch( (IGiKbPubGelSwitchH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbPubGelSwitchH" );
		}
	}

	@Override
	public void setGelSwitch( IGiKbPubGelSwitchH src ) {
		super.setGelInstruction( src );
		setRequiredValueExpansion(src.getRequiredValueExpansion());
		setOptionalNilExpansion(src.getOptionalNilExpansion());
		setOptionalEmptyExpansion(src.getOptionalEmptyExpansion());
		setRequiredDefaultExpansion(src.getRequiredDefaultExpansion());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment() 
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredGelInstId=" + "\"" + Long.toString( getRequiredGelInstId() ) + "\""
			+ " RequiredValueExpansion=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredValueExpansion() ) + "\""
			+ " OptionalNilExpansion=" + ( ( getOptionalNilExpansion() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalNilExpansion() ) + "\"" )
			+ " OptionalEmptyExpansion=" + ( ( getOptionalEmptyExpansion() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalEmptyExpansion() ) + "\"" )
			+ " RequiredDefaultExpansion=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredDefaultExpansion() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbBuffGelSwitch" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
