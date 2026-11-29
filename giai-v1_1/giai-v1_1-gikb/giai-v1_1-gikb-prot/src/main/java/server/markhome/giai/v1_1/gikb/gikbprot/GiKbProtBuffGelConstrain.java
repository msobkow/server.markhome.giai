// Description: Java 17 implJustProtementation of a GelConstrain buffer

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

public class GiKbProtBuffGelConstrain
	extends GiKbProtBuffGelInstruction
	implements IGiKbGelConstrain
{
	protected Long optionalHardConstraint;
	protected String optionalConstrainingName;
	protected Long optionalRemainderTenantId;
	protected long requiredRemainderGelCacheId;
	protected Long optionalRemainderInstId;

	public GiKbProtBuffGelConstrain() {
		super();
		optionalHardConstraint = null;
		optionalConstrainingName = null;
		optionalRemainderTenantId = null;
		requiredRemainderGelCacheId = IGiKbPubGelConstrain.REMAINDERGELCACHEID_INIT_VALUE;
		optionalRemainderInstId = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbProtGelConstrain.CLASS_CODE );
	}

	@Override
	public IGiKbProtGelInstruction getOptionalLookupRemainder(Long argRemainderTenantId,
		long argRemainderGelCacheId,
		Long argRemainderInstId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupRemainder", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtGelInstructionTable targetTable = targetBackingGiKb.getTableGelInstruction();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupRemainder", 0, "IGiKbProtSchema.getBackingGiKb().getTableGelInstruction()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalRemainderTenantId(), getRequiredRemainderGelCacheId(), getOptionalRemainderInstId()));
	}

	@Override
	public void setOptionalLookupRemainder(Long argRemainderTenantId,
		long argRemainderGelCacheId,
		Long argRemainderInstId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupRemainder-args", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtGelInstructionTable targetTable = targetBackingGiKb.getTableGelInstruction();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupRemainder", 0, "IGiKbSchema.getBackingGiKb().getTableGelInstruction()");
		}
		IGiKbProtGelInstruction found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argRemainderTenantId, argRemainderGelCacheId, argRemainderInstId);
		if (found == null || (found != null && ((found instanceof IGiKbProtGelInstruction) || (found instanceof IGiKbProtGelInstruction) || (found instanceof IGiKbPubGelInstruction)))) {
			super.setOptionalLookupRemainder(argRemainderTenantId, argRemainderGelCacheId, argRemainderInstId);
		optionalRemainderTenantId = argRemainderTenantId;
		requiredRemainderGelCacheId = argRemainderGelCacheId;
		optionalRemainderInstId = argRemainderInstId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupRemainder-args", "found", found, "IGiKbProtGelInstructionIGiKbProtGelInstructionIGiKbPubGelInstruction");
		}
	}

	@Override
	public void setOptionalLookupRemainder(IGiKbProtGelInstruction argObj) {

		if(argObj == null) {
			setJustProtOptionalRemainderTenantId(null);
			// Leave requiredRemainderGelCacheId alone because it is not nullable
			setJustProtOptionalRemainderInstId(null);
		}
		else {
			setJustProtOptionalRemainderTenantId(argObj.getRequiredTenantId());
			setJustProtRequiredRemainderGelCacheId(argObj.getRequiredGelCacheId());
			setJustProtOptionalRemainderInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public void setOptionalLookupRemainder(IGiKbPubGelInstruction argObj) {

		if(argObj == null) {
			setJustProtOptionalRemainderTenantId(null);
			// Leave requiredRemainderGelCacheId alone because it is not nullable
			setJustProtOptionalRemainderInstId(null);
		}
		else {
			setJustProtOptionalRemainderTenantId(argObj.getRequiredTenantId());
			setJustProtRequiredRemainderGelCacheId(argObj.getRequiredGelCacheId());
			setJustProtOptionalRemainderInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public Long getOptionalHardConstraint() {
		return(optionalHardConstraint);
	}

	@Override
	public void setOptionalHardConstraint( Long value ) {
		optionalHardConstraint = value;
	}

	@Override
	public String getOptionalConstrainingName() {
		return(optionalConstrainingName);
	}

	public void setOptionalConstrainingName( String value ) {
		if( value != null && value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalConstrainingName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		optionalConstrainingName = value;
	}

	@Override
	public Long getOptionalRemainderTenantId() {
		return(optionalRemainderTenantId);
	}

	@Override
	public void setOptionalRemainderTenantId( Long value ) {
		if( value < IGiKbPubGelConstrain.REMAINDERTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalRemainderTenantId",
				1,
				"value",
				value,
				IGiKbPubGelConstrain.REMAINDERTENANTID_MIN_VALUE );
		}
		optionalRemainderTenantId = value;
	}

	@Override
	public long getRequiredRemainderGelCacheId() {
		return(requiredRemainderGelCacheId);
	}

	@Override
	public void setRequiredRemainderGelCacheId( long value ) {
		if( value < IGiKbPubGelConstrain.REMAINDERGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredRemainderGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelConstrain.REMAINDERGELCACHEID_MIN_VALUE );
		}
		requiredRemainderGelCacheId = value;
	}

	@Override
	public Long getOptionalRemainderInstId() {
		return(optionalRemainderInstId);
	}

	@Override
	public void setOptionalRemainderInstId( Long value ) {
		if( value < IGiKbPubGelConstrain.REMAINDERINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalRemainderInstId",
				1,
				"value",
				value,
				IGiKbPubGelConstrain.REMAINDERINSTID_MIN_VALUE );
		}
		optionalRemainderInstId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbProtGelConstrain rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalHardConstraint() != null ) {
				if( rhs.getOptionalHardConstraint() != null ) {
					if( ! getOptionalHardConstraint().equals( rhs.getOptionalHardConstraint() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( false );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					if( ! getOptionalConstrainingName().equals( rhs.getOptionalConstrainingName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( false );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelConstrainH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalHardConstraint() != null ) {
				if( rhs.getOptionalHardConstraint() != null ) {
					if( ! getOptionalHardConstraint().equals( rhs.getOptionalHardConstraint() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( false );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					if( ! getOptionalConstrainingName().equals( rhs.getOptionalConstrainingName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( false );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelInstructionHPKey ) {
			IGiKbProtGelInstructionHPKey rhs = (IGiKbProtGelInstructionHPKey)obj;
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
		else if( obj instanceof IGiKbProtGelConstrainByRemainderIdxKey rhs ) {
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelConstrain rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalHardConstraint() != null ) {
				if( rhs.getOptionalHardConstraint() != null ) {
					if( ! getOptionalHardConstraint().equals( rhs.getOptionalHardConstraint() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( false );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					if( ! getOptionalConstrainingName().equals( rhs.getOptionalConstrainingName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( false );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelConstrainH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalHardConstraint() != null ) {
				if( rhs.getOptionalHardConstraint() != null ) {
					if( ! getOptionalHardConstraint().equals( rhs.getOptionalHardConstraint() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( false );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					if( ! getOptionalConstrainingName().equals( rhs.getOptionalConstrainingName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( false );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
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
		else if( obj instanceof IGiKbProtGelConstrainByRemainderIdxKey rhs ) {
			if( getOptionalRemainderTenantId() != null ) {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					if( ! getOptionalRemainderTenantId().equals( rhs.getOptionalRemainderTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( false );
				}
			}
			if( getRequiredRemainderGelCacheId() != rhs.getRequiredRemainderGelCacheId() ) {
				return( false );
			}
			if( getOptionalRemainderInstId() != null ) {
				if( rhs.getOptionalRemainderInstId() != null ) {
					if( ! getOptionalRemainderInstId().equals( rhs.getOptionalRemainderInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( false );
				}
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
		if( getOptionalHardConstraint() != null ) {
			hashCode = hashCode + getOptionalHardConstraint().hashCode();
		}
		if( getOptionalConstrainingName() != null ) {
			hashCode = hashCode + getOptionalConstrainingName().hashCode();
		}
		if( getOptionalRemainderTenantId() != null ) {
			hashCode = hashCode + getOptionalRemainderTenantId().hashCode();
		}
		hashCode = hashCode + (int)( getRequiredRemainderGelCacheId() );
		if( getOptionalRemainderInstId() != null ) {
			hashCode = hashCode + getOptionalRemainderInstId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbProtGelConstrain rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalHardConstraint() != null ) {
				Long lhsHardConstraint = getOptionalHardConstraint();
				if( rhs.getOptionalHardConstraint() != null ) {
					Long rhsHardConstraint = rhs.getOptionalHardConstraint();
					cmp = lhsHardConstraint.compareTo( rhsHardConstraint );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( -1 );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					cmp = getOptionalConstrainingName().compareTo( rhs.getOptionalConstrainingName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( -1 );
				}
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
		else if( obj instanceof IGiKbProtGelConstrainH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalHardConstraint() != null ) {
				Long lhsHardConstraint = getOptionalHardConstraint();
				if( rhs.getOptionalHardConstraint() != null ) {
					Long rhsHardConstraint = rhs.getOptionalHardConstraint();
					cmp = lhsHardConstraint.compareTo( rhsHardConstraint );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( -1 );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					cmp = getOptionalConstrainingName().compareTo( rhs.getOptionalConstrainingName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelConstrainByRemainderIdxKey rhs ) {
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelConstrain rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalHardConstraint() != null ) {
				Long lhsHardConstraint = getOptionalHardConstraint();
				if( rhs.getOptionalHardConstraint() != null ) {
					Long rhsHardConstraint = rhs.getOptionalHardConstraint();
					cmp = lhsHardConstraint.compareTo( rhsHardConstraint );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( -1 );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					cmp = getOptionalConstrainingName().compareTo( rhs.getOptionalConstrainingName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( -1 );
				}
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
		else if( obj instanceof IGiKbPubGelConstrainH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalHardConstraint() != null ) {
				Long lhsHardConstraint = getOptionalHardConstraint();
				if( rhs.getOptionalHardConstraint() != null ) {
					Long rhsHardConstraint = rhs.getOptionalHardConstraint();
					cmp = lhsHardConstraint.compareTo( rhsHardConstraint );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalHardConstraint() != null ) {
					return( -1 );
				}
			}
			if( getOptionalConstrainingName() != null ) {
				if( rhs.getOptionalConstrainingName() != null ) {
					cmp = getOptionalConstrainingName().compareTo( rhs.getOptionalConstrainingName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalConstrainingName() != null ) {
					return( -1 );
				}
			}
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelConstrainByRemainderIdxKey rhs ) {
			if( getOptionalRemainderTenantId() != null ) {
				Long lhsRemainderTenantId = getOptionalRemainderTenantId();
				if( rhs.getOptionalRemainderTenantId() != null ) {
					Long rhsRemainderTenantId = rhs.getOptionalRemainderTenantId();
					cmp = lhsRemainderTenantId.compareTo( rhsRemainderTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderTenantId() != null ) {
					return( -1 );
				}
			}
			if( getRequiredRemainderGelCacheId() < rhs.getRequiredRemainderGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredRemainderGelCacheId() > rhs.getRequiredRemainderGelCacheId() ) {
				return( 1 );
			}
			if( getOptionalRemainderInstId() != null ) {
				Long lhsRemainderInstId = getOptionalRemainderInstId();
				if( rhs.getOptionalRemainderInstId() != null ) {
					Long rhsRemainderInstId = rhs.getOptionalRemainderInstId();
					cmp = lhsRemainderInstId.compareTo( rhsRemainderInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRemainderInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else {
			cmp = super.compareTo( obj );
			return( cmp );
		}
	}

	@Override
	public void set( IGiKbProtGelInstruction src ) {
		if( src instanceof GiKbProtBuffGelConstrain ) {
			setJustProtGelConstrain( (GiKbProtBuffGelConstrain)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbProtBuffGelConstrain" );
		}
	}

	@Override
	public void setGelConstrain( IGiKbProtGelConstrain src ) {
		super.setGelInstruction( src );
		setJustProtOptionalLookupRemainder(src.getOptionalLookupRemainder());
		setJustProtOptionalHardConstraint(src.getOptionalHardConstraint());
		setJustProtOptionalConstrainingName(src.getOptionalConstrainingName());
		setJustProtOptionalRemainderTenantId(src.getOptionalRemainderTenantId());
		setJustProtRequiredRemainderGelCacheId(src.getRequiredRemainderGelCacheId());
		setJustProtOptionalRemainderInstId(src.getOptionalRemainderInstId());
	}

	@Override
	public void set( IGiKbProtGelInstructionH src ) {
		if( src instanceof IGiKbPubGelConstrainH ) {
			setGelConstrain( (IGiKbPubGelConstrainH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbPubGelConstrainH" );
		}
	}

	@Override
	public void setGelConstrain( IGiKbProtGelConstrainH src ) {
		super.setGelInstruction( src );
		setJustProtOptionalLookupRemainder(src.getOptionalLookupRemainder());
		setJustProtOptionalHardConstraint(src.getOptionalHardConstraint());
		setJustProtOptionalConstrainingName(src.getOptionalConstrainingName());
		setJustProtOptionalRemainderTenantId(src.getOptionalRemainderTenantId());
		setJustProtRequiredRemainderGelCacheId(src.getRequiredRemainderGelCacheId());
		setJustProtOptionalRemainderInstId(src.getOptionalRemainderInstId());
	}

	@Override
	public void set( IGiKbPubGelInstruction src ) {
		if( src instanceof GiKbPubProtBuffGelConstrain ) {
			setJustProtGelConstrain( (GiKbPubProtBuffGelConstrain)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbPubProtBuffGelConstrain" );
		}
	}

	@Override
	public void setGelConstrain( IGiKbPubGelConstrain src ) {
		super.setGelInstruction( src );
		setJustProtOptionalLookupRemainder(src.getOptionalLookupRemainder());
		setJustProtOptionalHardConstraint(src.getOptionalHardConstraint());
		setJustProtOptionalConstrainingName(src.getOptionalConstrainingName());
		setJustProtOptionalRemainderTenantId(src.getOptionalRemainderTenantId());
		setJustProtRequiredRemainderGelCacheId(src.getRequiredRemainderGelCacheId());
		setJustProtOptionalRemainderInstId(src.getOptionalRemainderInstId());
	}

	@Override
	public void set( IGiKbPubGelInstructionH src ) {
		if( src instanceof IGiKbPubGelConstrainH ) {
			setGelConstrain( (IGiKbPubGelConstrainH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbPubGelConstrainH" );
		}
	}

	@Override
	public void setGelConstrain( IGiKbPubGelConstrainH src ) {
		super.setGelInstruction( src );
		setJustProtOptionalLookupRemainder(src.getOptionalLookupRemainder());
		setJustProtOptionalHardConstraint(src.getOptionalHardConstraint());
		setJustProtOptionalConstrainingName(src.getOptionalConstrainingName());
		setJustProtOptionalRemainderTenantId(src.getOptionalRemainderTenantId());
		setJustProtRequiredRemainderGelCacheId(src.getRequiredRemainderGelCacheId());
		setJustProtOptionalRemainderInstId(src.getOptionalRemainderInstId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment()  + "\"" + Long.toString( getRequiredTenantId() ) + "\"" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\"" + "\"" + Long.toString( getRequiredGelInstId() ) + "\"" + ( ( getOptionalHardConstraint() == null ) ? "null" : "\"" + getOptionalHardConstraint().toString() + "\"" ) + ( ( getOptionalConstrainingName() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalConstrainingName() ) + "\"" ) + ( ( getOptionalRemainderTenantId() == null ) ? "null" : "\"" + getOptionalRemainderTenantId().toString() + "\"" ) + "\"" + Long.toString( getRequiredRemainderGelCacheId() ) + "\"" + ( ( getOptionalRemainderInstId() == null ) ? "null" : "\"" + getOptionalRemainderInstId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbProtBuffGelConstrain" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
