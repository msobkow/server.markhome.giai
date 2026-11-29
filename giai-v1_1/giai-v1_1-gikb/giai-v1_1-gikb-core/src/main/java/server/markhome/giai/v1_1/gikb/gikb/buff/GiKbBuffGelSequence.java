// Description: Java 25 implementation of a GelSequence buffer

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

public class GiKbBuffGelSequence
	extends GiKbBuffGelInstruction
	implements IGiKbGelSequence
{
	protected Long optionalFirstInstTenantId;
	protected Long optionalFirstInstGelCacheId;
	protected Long optionalFirstInstId;
	protected Long optionalLastInstTenantId;
	protected Long optionalLastInstGelCacheId;
	protected Long optionalLastInstId;

	public GiKbBuffGelSequence() {
		super();
		optionalFirstInstTenantId = null;
		optionalFirstInstGelCacheId = null;
		optionalFirstInstId = null;
		optionalLastInstTenantId = null;
		optionalLastInstGelCacheId = null;
		optionalLastInstId = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbGelSequence.CLASS_CODE );
	}

	@Override
	public IGiKbGelCall getOptionalLookupFirstInst() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupFirstInst", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupFirstInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbGelCall targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalFirstInstTenantId(), getOptionalFirstInstGelCacheId(), getOptionalFirstInstId());
		return(targetRec);
	}

	@Override
	public IGiKbGelCall getOptionalLookupFirstInst() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupFirstInst", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupFirstInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbGelCall targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalFirstInstTenantId(), getOptionalFirstInstGelCacheId(), getOptionalFirstInstId());
		return(targetRec);
	}

	@Override
	public IGiKbGelCall getOptionalLookupFirstInst() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupFirstInst", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupFirstInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbPubGelCall targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalFirstInstTenantId(), getOptionalFirstInstGelCacheId(), getOptionalFirstInstId());
		return(targetRec);
	}

	@Override
	public void setOptionalLookupFirstInst(Long argFirstInstTenantId,
		Long argFirstInstGelCacheId,
		Long argFirstInstId) {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupFirstInst-args", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupFirstInst", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCall found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argFirstInstTenantId, argFirstInstGelCacheId, argFirstInstId);
		if (found == null || (found != null && ((found instanceof IGiKbGelCall) || (found instanceof IGiKbProtGelCall) || (found instanceof IGiKbPubGelCall)))) {
		optionalFirstInstTenantId = argFirstInstTenantId;
		optionalFirstInstGelCacheId = argFirstInstGelCacheId;
		optionalFirstInstId = argFirstInstId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupFirstInst-args", "found", found, "IGiKbGelCallIGiKbProtGelCallIGiKbPubGelCall");
		}
	}

	@Override
	public void setOptionalLookupFirstInst(IGiKbGelCall argObj) {
		if(argObj == null) {
			setOptionalFirstInstTenantId(null);
			setOptionalFirstInstGelCacheId(null);
			setOptionalFirstInstId(null);
		}
		else {
			setOptionalFirstInstTenantId(argObj.getRequiredTenantId());
			setOptionalFirstInstGelCacheId(argObj.getRequiredGelCacheId());
			setOptionalFirstInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public IGiKbGelCall getOptionalLookupLastInst() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupLastInst", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupLastInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbGelCall targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalLastInstTenantId(), getOptionalLastInstGelCacheId(), getOptionalLastInstId());
		return(targetRec);
	}

	@Override
	public IGiKbGelCall getOptionalLookupLastInst() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupLastInst", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupLastInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbGelCall targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalLastInstTenantId(), getOptionalLastInstGelCacheId(), getOptionalLastInstId());
		return(targetRec);
	}

	@Override
	public IGiKbGelCall getOptionalLookupLastInst() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupLastInst", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupLastInst", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbPubGelCall targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalLastInstTenantId(), getOptionalLastInstGelCacheId(), getOptionalLastInstId());
		return(targetRec);
	}

	@Override
	public void setOptionalLookupLastInst(Long argLastInstTenantId,
		Long argLastInstGelCacheId,
		Long argLastInstId) {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupLastInst-args", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupLastInst", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCall found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argLastInstTenantId, argLastInstGelCacheId, argLastInstId);
		if (found == null || (found != null && ((found instanceof IGiKbGelCall) || (found instanceof IGiKbProtGelCall) || (found instanceof IGiKbPubGelCall)))) {
		optionalLastInstTenantId = argLastInstTenantId;
		optionalLastInstGelCacheId = argLastInstGelCacheId;
		optionalLastInstId = argLastInstId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupLastInst-args", "found", found, "IGiKbGelCallIGiKbProtGelCallIGiKbPubGelCall");
		}
	}

	@Override
	public void setOptionalLookupLastInst(IGiKbGelCall argObj) {
		if(argObj == null) {
			setOptionalLastInstTenantId(null);
			setOptionalLastInstGelCacheId(null);
			setOptionalLastInstId(null);
		}
		else {
			setOptionalLastInstTenantId(argObj.getRequiredTenantId());
			setOptionalLastInstGelCacheId(argObj.getRequiredGelCacheId());
			setOptionalLastInstId(argObj.getRequiredGelInstId());
		}
	}

	@Override
	public List<IGiKbGelCall> getOptionalChildrenCalls() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenCalls", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenCalls", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbGelCall[] targetArr = targetTable.readDerivedBySeqIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId(), getRequiredGelCacheId(), getRequiredGelInstId());
		if( targetArr != null ) {
			List<IGiKbGelCall> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbGelCall> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbGelCall> getOptionalChildrenCalls() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenCalls", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenCalls", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbGelCall[] targetArr = targetTable.readDerivedBySeqIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId(), getRequiredGelCacheId(), getRequiredGelInstId());
		if( targetArr != null ) {
			List<IGiKbGelCall> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbGelCall> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public List<IGiKbGelCall> getOptionalChildrenCalls() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenCalls", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbGelCallTable targetTable = targetBackingGiKb.getTableGelCall();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalChildrenCalls", 0, "IGiKbSchema.getBackingGiKb().getTableGelCall()");
		}
		IGiKbPubGelCall[] targetArr = targetTable.readDerivedBySeqIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredTenantId(), getRequiredGelCacheId(), getRequiredGelInstId());
		if( targetArr != null ) {
			List<IGiKbPubGelCall> results = new ArrayList<>(targetArr.length);
			for (int idx = 0; idx < targetArr.length; idx++) {
				results.add(targetArr[idx]);
			}
			return( results );
		}
		else {
			List<IGiKbPubGelCall> results = new ArrayList<>();
			return( results );
		}
	}

	@Override
	public Long getOptionalFirstInstTenantId() {
		return(optionalFirstInstTenantId);
	}

	@Override
	public void setOptionalFirstInstTenantId( Long value ) {
		if( value < IGiKbPubGelSequence.FIRSTINSTTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalFirstInstTenantId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.FIRSTINSTTENANTID_MIN_VALUE );
		}
		optionalFirstInstTenantId = value;
	}

	@Override
	public Long getOptionalFirstInstGelCacheId() {
		return(optionalFirstInstGelCacheId);
	}

	@Override
	public void setOptionalFirstInstGelCacheId( Long value ) {
		if( value < IGiKbPubGelSequence.FIRSTINSTGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalFirstInstGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.FIRSTINSTGELCACHEID_MIN_VALUE );
		}
		optionalFirstInstGelCacheId = value;
	}

	@Override
	public Long getOptionalFirstInstId() {
		return(optionalFirstInstId);
	}

	@Override
	public void setOptionalFirstInstId( Long value ) {
		if( value < IGiKbPubGelSequence.FIRSTINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalFirstInstId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.FIRSTINSTID_MIN_VALUE );
		}
		optionalFirstInstId = value;
	}

	@Override
	public Long getOptionalLastInstTenantId() {
		return(optionalLastInstTenantId);
	}

	@Override
	public void setOptionalLastInstTenantId( Long value ) {
		if( value < IGiKbPubGelSequence.LASTINSTTENANTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalLastInstTenantId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.LASTINSTTENANTID_MIN_VALUE );
		}
		optionalLastInstTenantId = value;
	}

	@Override
	public Long getOptionalLastInstGelCacheId() {
		return(optionalLastInstGelCacheId);
	}

	@Override
	public void setOptionalLastInstGelCacheId( Long value ) {
		if( value < IGiKbPubGelSequence.LASTINSTGELCACHEID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalLastInstGelCacheId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.LASTINSTGELCACHEID_MIN_VALUE );
		}
		optionalLastInstGelCacheId = value;
	}

	@Override
	public Long getOptionalLastInstId() {
		return(optionalLastInstId);
	}

	@Override
	public void setOptionalLastInstId( Long value ) {
		if( value < IGiKbPubGelSequence.LASTINSTID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalLastInstId",
				1,
				"value",
				value,
				IGiKbPubGelSequence.LASTINSTID_MIN_VALUE );
		}
		optionalLastInstId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbGelSequence rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelSequenceH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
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
		else if( obj instanceof IGiKbGelSequenceByFirstInstIdxKey rhs ) {
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelSequenceByLastInstIdxKey rhs ) {
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSequence rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtGelSequenceH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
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
		else if( obj instanceof IGiKbGelSequenceByFirstInstIdxKey rhs ) {
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelSequenceByLastInstIdxKey rhs ) {
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelSequence rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelSequenceH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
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
		else if( obj instanceof IGiKbGelSequenceByFirstInstIdxKey rhs ) {
			if( getOptionalFirstInstTenantId() != null ) {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					if( ! getOptionalFirstInstTenantId().equals( rhs.getOptionalFirstInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					if( ! getOptionalFirstInstGelCacheId().equals( rhs.getOptionalFirstInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				if( rhs.getOptionalFirstInstId() != null ) {
					if( ! getOptionalFirstInstId().equals( rhs.getOptionalFirstInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbGelSequenceByLastInstIdxKey rhs ) {
			if( getOptionalLastInstTenantId() != null ) {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					if( ! getOptionalLastInstTenantId().equals( rhs.getOptionalLastInstTenantId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					if( ! getOptionalLastInstGelCacheId().equals( rhs.getOptionalLastInstGelCacheId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( false );
				}
			}
			if( getOptionalLastInstId() != null ) {
				if( rhs.getOptionalLastInstId() != null ) {
					if( ! getOptionalLastInstId().equals( rhs.getOptionalLastInstId() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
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
		if( getOptionalFirstInstTenantId() != null ) {
			hashCode = hashCode + getOptionalFirstInstTenantId().hashCode();
		}
		if( getOptionalFirstInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalFirstInstGelCacheId().hashCode();
		}
		if( getOptionalFirstInstId() != null ) {
			hashCode = hashCode + getOptionalFirstInstId().hashCode();
		}
		if( getOptionalLastInstTenantId() != null ) {
			hashCode = hashCode + getOptionalLastInstTenantId().hashCode();
		}
		if( getOptionalLastInstGelCacheId() != null ) {
			hashCode = hashCode + getOptionalLastInstGelCacheId().hashCode();
		}
		if( getOptionalLastInstId() != null ) {
			hashCode = hashCode + getOptionalLastInstId().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbGelSequence rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( -1 );
				}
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
		else if( obj instanceof IGiKbGelSequenceH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbGelSequenceByFirstInstIdxKey rhs ) {
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbGelSequenceByLastInstIdxKey rhs ) {
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSequence rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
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
		else if( obj instanceof IGiKbProtGelSequenceH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSequenceByFirstInstIdxKey rhs ) {
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelSequenceByLastInstIdxKey rhs ) {
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSequence rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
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
		else if( obj instanceof IGiKbPubGelSequenceH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSequenceByFirstInstIdxKey rhs ) {
			if( getOptionalFirstInstTenantId() != null ) {
				Long lhsFirstInstTenantId = getOptionalFirstInstTenantId();
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					Long rhsFirstInstTenantId = rhs.getOptionalFirstInstTenantId();
					cmp = lhsFirstInstTenantId.compareTo( rhsFirstInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstGelCacheId() != null ) {
				Long lhsFirstInstGelCacheId = getOptionalFirstInstGelCacheId();
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					Long rhsFirstInstGelCacheId = rhs.getOptionalFirstInstGelCacheId();
					cmp = lhsFirstInstGelCacheId.compareTo( rhsFirstInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalFirstInstId() != null ) {
				Long lhsFirstInstId = getOptionalFirstInstId();
				if( rhs.getOptionalFirstInstId() != null ) {
					Long rhsFirstInstId = rhs.getOptionalFirstInstId();
					cmp = lhsFirstInstId.compareTo( rhsFirstInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalFirstInstId() != null ) {
					return( -1 );
				}
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelSequenceByLastInstIdxKey rhs ) {
			if( getOptionalLastInstTenantId() != null ) {
				Long lhsLastInstTenantId = getOptionalLastInstTenantId();
				if( rhs.getOptionalLastInstTenantId() != null ) {
					Long rhsLastInstTenantId = rhs.getOptionalLastInstTenantId();
					cmp = lhsLastInstTenantId.compareTo( rhsLastInstTenantId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstTenantId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstGelCacheId() != null ) {
				Long lhsLastInstGelCacheId = getOptionalLastInstGelCacheId();
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					Long rhsLastInstGelCacheId = rhs.getOptionalLastInstGelCacheId();
					cmp = lhsLastInstGelCacheId.compareTo( rhsLastInstGelCacheId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstGelCacheId() != null ) {
					return( -1 );
				}
			}
			if( getOptionalLastInstId() != null ) {
				Long lhsLastInstId = getOptionalLastInstId();
				if( rhs.getOptionalLastInstId() != null ) {
					Long rhsLastInstId = rhs.getOptionalLastInstId();
					cmp = lhsLastInstId.compareTo( rhsLastInstId );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalLastInstId() != null ) {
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
	public void set( IGiKbGelInstruction src ) {
		if( src instanceof GiKbBuffGelSequence ) {
			setGelSequence( (GiKbBuffGelSequence)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbBuffGelSequence" );
		}
	}

	@Override
	public void setGelSequence( IGiKbGelSequence src ) {
		super.setGelInstruction( src );
		setOptionalLookupFirstInst(src.getOptionalLookupFirstInst());
		setOptionalLookupLastInst(src.getOptionalLookupLastInst());
		setOptionalFirstInstTenantId(src.getOptionalFirstInstTenantId());
		setOptionalFirstInstGelCacheId(src.getOptionalFirstInstGelCacheId());
		setOptionalFirstInstId(src.getOptionalFirstInstId());
		setOptionalLastInstTenantId(src.getOptionalLastInstTenantId());
		setOptionalLastInstGelCacheId(src.getOptionalLastInstGelCacheId());
		setOptionalLastInstId(src.getOptionalLastInstId());
	}

	@Override
	public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelSequenceH ) {
			setGelSequence( (IGiKbGelSequenceH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelSequenceH" );
		}
	}

	@Override
	public void setGelSequence( IGiKbGelSequenceH src ) {
		super.setGelInstruction( src );
		setOptionalLookupFirstInst(src.getOptionalLookupFirstInst());
		setOptionalLookupLastInst(src.getOptionalLookupLastInst());
		setOptionalFirstInstTenantId(src.getOptionalFirstInstTenantId());
		setOptionalFirstInstGelCacheId(src.getOptionalFirstInstGelCacheId());
		setOptionalFirstInstId(src.getOptionalFirstInstId());
		setOptionalLastInstTenantId(src.getOptionalLastInstTenantId());
		setOptionalLastInstGelCacheId(src.getOptionalLastInstGelCacheId());
		setOptionalLastInstId(src.getOptionalLastInstId());
	}

	@Override
	public void set( IGiKbProtGelInstruction src ) {
		if( src instanceof GiKbProtBuffGelSequence ) {
			setGelSequence( (GiKbProtBuffGelSequence)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbProtBuffGelSequence" );
		}
	}

	@Override
	public void setGelSequence( IGiKbProtGelSequence src ) {
		super.setGelInstruction( src );
		setOptionalLookupFirstInst(src.getOptionalLookupFirstInst());
		setOptionalLookupLastInst(src.getOptionalLookupLastInst());
		setOptionalFirstInstTenantId(src.getOptionalFirstInstTenantId());
		setOptionalFirstInstGelCacheId(src.getOptionalFirstInstGelCacheId());
		setOptionalFirstInstId(src.getOptionalFirstInstId());
		setOptionalLastInstTenantId(src.getOptionalLastInstTenantId());
		setOptionalLastInstGelCacheId(src.getOptionalLastInstGelCacheId());
		setOptionalLastInstId(src.getOptionalLastInstId());
	}

	@Override
	public void set( IGiKbProtGelInstructionH src ) {
		if( src instanceof IGiKbProtGelSequenceH ) {
			setGelSequence( (IGiKbProtGelSequenceH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbProtGelSequenceH" );
		}
	}

	@Override
	public void setGelSequence( IGiKbProtGelSequenceH src ) {
		super.setGelInstruction( src );
		setOptionalLookupFirstInst(src.getOptionalLookupFirstInst());
		setOptionalLookupLastInst(src.getOptionalLookupLastInst());
		setOptionalFirstInstTenantId(src.getOptionalFirstInstTenantId());
		setOptionalFirstInstGelCacheId(src.getOptionalFirstInstGelCacheId());
		setOptionalFirstInstId(src.getOptionalFirstInstId());
		setOptionalLastInstTenantId(src.getOptionalLastInstTenantId());
		setOptionalLastInstGelCacheId(src.getOptionalLastInstGelCacheId());
		setOptionalLastInstId(src.getOptionalLastInstId());
	}

	@Override
	public void set( IGiKbPubGelInstruction src ) {
		if( src instanceof GiKbPubBuffGelSequence ) {
			setGelSequence( (GiKbPubBuffGelSequence)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbPubBuffGelSequence" );
		}
	}

	@Override
	public void setGelSequence( IGiKbPubGelSequence src ) {
		super.setGelInstruction( src );
		setOptionalLookupFirstInst(src.getOptionalLookupFirstInst());
		setOptionalLookupLastInst(src.getOptionalLookupLastInst());
		setOptionalFirstInstTenantId(src.getOptionalFirstInstTenantId());
		setOptionalFirstInstGelCacheId(src.getOptionalFirstInstGelCacheId());
		setOptionalFirstInstId(src.getOptionalFirstInstId());
		setOptionalLastInstTenantId(src.getOptionalLastInstTenantId());
		setOptionalLastInstGelCacheId(src.getOptionalLastInstGelCacheId());
		setOptionalLastInstId(src.getOptionalLastInstId());
	}

	@Override
	public void set( IGiKbPubGelInstructionH src ) {
		if( src instanceof IGiKbPubGelSequenceH ) {
			setGelSequence( (IGiKbPubGelSequenceH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbPubGelSequenceH" );
		}
	}

	@Override
	public void setGelSequence( IGiKbPubGelSequenceH src ) {
		super.setGelInstruction( src );
		setOptionalLookupFirstInst(src.getOptionalLookupFirstInst());
		setOptionalLookupLastInst(src.getOptionalLookupLastInst());
		setOptionalFirstInstTenantId(src.getOptionalFirstInstTenantId());
		setOptionalFirstInstGelCacheId(src.getOptionalFirstInstGelCacheId());
		setOptionalFirstInstId(src.getOptionalFirstInstId());
		setOptionalLastInstTenantId(src.getOptionalLastInstTenantId());
		setOptionalLastInstGelCacheId(src.getOptionalLastInstGelCacheId());
		setOptionalLastInstId(src.getOptionalLastInstId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment() 
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredGelInstId=" + "\"" + Long.toString( getRequiredGelInstId() ) + "\""
			+ " OptionalFirstInstTenantId=" + ( ( getOptionalFirstInstTenantId() == null ) ? "null" : "\"" + getOptionalFirstInstTenantId().toString() + "\"" )
			+ " OptionalFirstInstGelCacheId=" + ( ( getOptionalFirstInstGelCacheId() == null ) ? "null" : "\"" + getOptionalFirstInstGelCacheId().toString() + "\"" )
			+ " OptionalFirstInstId=" + ( ( getOptionalFirstInstId() == null ) ? "null" : "\"" + getOptionalFirstInstId().toString() + "\"" )
			+ " OptionalLastInstTenantId=" + ( ( getOptionalLastInstTenantId() == null ) ? "null" : "\"" + getOptionalLastInstTenantId().toString() + "\"" )
			+ " OptionalLastInstGelCacheId=" + ( ( getOptionalLastInstGelCacheId() == null ) ? "null" : "\"" + getOptionalLastInstGelCacheId().toString() + "\"" )
			+ " OptionalLastInstId=" + ( ( getOptionalLastInstId() == null ) ? "null" : "\"" + getOptionalLastInstId().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbBuffGelSequence" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
