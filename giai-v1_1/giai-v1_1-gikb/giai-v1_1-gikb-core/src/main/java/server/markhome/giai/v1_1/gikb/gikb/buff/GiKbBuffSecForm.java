// Description: Java 25 implementation of a SecForm buffer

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

public class GiKbBuffSecForm
	implements IGiKbSecForm, Comparable<Object>, Serializable
{
	protected IGiKbSecFormPKey pkey = new GiKbBuffSecFormPKey();
	protected int requiredRevision;
	protected CFDbKeyHash256 createdByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_CREATED_BY);
	protected CFDbKeyHash256 createdBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);
	protected LocalDateTime createdAt = LocalDateTime.now();
	protected CFDbKeyHash256 updatedByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_UPDATED_BY);
	protected CFDbKeyHash256 updatedBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);
	protected LocalDateTime updatedAt = LocalDateTime.now();
	protected int requiredSecAppId;
	protected String requiredJEEServletMapName;

	public GiKbBuffSecForm() {
		pkey = new GiKbBuffSecFormPKey();
		requiredSecAppId = IGiKbPubSecForm.SECAPPID_INIT_VALUE;
		requiredJEEServletMapName = IGiKbPubSecForm.JEESERVLETMAPNAME_INIT_VALUE;
	}

	@Override
	public IGiKbSecFormPKey getPKey() {
		return(pkey);
	}

	@Override
	public void setPKey(IGiKbSecFormPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else {
			this.pkey = pkey;
		}
	}

	@Override
	public long getRequiredClusterId() {
		return(getPKey().getRequiredClusterId());
	}

	@Override
	public void setRequiredClusterId( long value ) {
		if( value < IGiKbPubSecForm.CLUSTERID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredClusterId",
				1,
				"value",
				value,
				IGiKbPubSecForm.CLUSTERID_MIN_VALUE );
		}
		getPKey().setRequiredClusterId(value);
	}

	@Override
	public int getRequiredSecFormId() {
		return(getPKey().getRequiredSecFormId());
	}

	@Override
	public void setRequiredSecFormId( int value ) {
		if( value < IGiKbPubSecForm.SECFORMID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredSecFormId",
				1,
				"value",
				value,
				IGiKbPubSecForm.SECFORMID_MIN_VALUE );
		}
		getPKey().setRequiredSecFormId(value);
	}

	@Override
	public IGiKbCluster getRequiredOwnerCluster() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerCluster", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbClusterTable targetTable = targetBackingGiKb.getTableCluster();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerCluster", 0, "IGiKbSchema.getBackingGiKb().getTableCluster()");
		}
		IGiKbCluster targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId());
		return(targetRec);
	}

	@Override
	public IGiKbCluster getRequiredOwnerCluster() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerCluster", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbClusterTable targetTable = targetBackingGiKb.getTableCluster();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerCluster", 0, "IGiKbSchema.getBackingGiKb().getTableCluster()");
		}
		IGiKbCluster targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId());
		return(targetRec);
	}

	@Override
	public IGiKbCluster getRequiredOwnerCluster() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerCluster", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbClusterTable targetTable = targetBackingGiKb.getTableCluster();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerCluster", 0, "IGiKbSchema.getBackingGiKb().getTableCluster()");
		}
		IGiKbPubCluster targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId());
		return(targetRec);
	}

	@Override
	public void setRequiredOwnerCluster(IGiKbCluster argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerCluster", 1, "argObj");
		}
		else {
			setRequiredClusterId(argObj.getRequiredId());
		}
	}

	@Override
	public void setRequiredOwnerCluster(IGiKbProtCluster argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerCluster", 1, "argObj");
		}
		else {
			setRequiredClusterId(argObj.getRequiredId());
		}
	}

	@Override
	public void setRequiredOwnerCluster(IGiKbPubCluster argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerCluster", 1, "argObj");
		}
		else {
			setRequiredClusterId(argObj.getRequiredId());
		}
	}

	@Override
	public CFDbKeyHash256 getCreatedByUserId() {
		return( createdByUserId );
	}

	@Override
	public void setCreatedByUserId( CFDbKeyHash256 value ) {
		createdByUserId = value;
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( createdAt );
	}

	@Override
	public void setCreatedAt( LocalDateTime value ) {
		createdAt = value;
	}

	@Override
	public CFDbKeyHash256 getUpdatedByUserId() {
		return( updatedByUserId );
	}

	@Override
	public void setUpdatedByUserId( CFDbKeyHash256 value ) {
		updatedByUserId = value;
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( updatedAt );
	}

	@Override
	public void setUpdatedAt( LocalDateTime value ) {
		updatedAt = value;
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
		return( IGiKbSecForm.CLASS_CODE );
	}

	@Override
	public IGiKbSecApp getRequiredContainerApplication() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerApplication", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecAppTable targetTable = targetBackingGiKb.getTableSecApp();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerApplication", 0, "IGiKbSchema.getBackingGiKb().getTableSecApp()");
		}
		IGiKbSecApp targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecAppId());
		return(targetRec);
	}

	@Override
	public IGiKbSecApp getRequiredContainerApplication() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerApplication", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecAppTable targetTable = targetBackingGiKb.getTableSecApp();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerApplication", 0, "IGiKbSchema.getBackingGiKb().getTableSecApp()");
		}
		IGiKbSecApp targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecAppId());
		return(targetRec);
	}

	@Override
	public IGiKbSecApp getRequiredContainerApplication() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerApplication", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecAppTable targetTable = targetBackingGiKb.getTableSecApp();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerApplication", 0, "IGiKbSchema.getBackingGiKb().getTableSecApp()");
		}
		IGiKbPubSecApp targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecAppId());
		return(targetRec);
	}

	@Override
	public void setRequiredContainerApplication(long argClusterId,
		int argSecAppId) {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerApplication-args", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecAppTable targetTable = targetBackingGiKb.getTableSecApp();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerApplication", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecApp found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId, argSecAppId);
		if (found == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerApplication-args", 0, "found");
		}
		else if ((found instanceof IGiKbSecApp) || (found instanceof IGiKbProtSecApp) || (found instanceof IGiKbPubSecApp)) {
		requiredClusterId = argClusterId;
		requiredSecAppId = argSecAppId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setRequiredContainerApplication-args", "found", found, "IGiKbSecAppIGiKbProtSecAppIGiKbPubSecApp");
		}
	}

	@Override
	public void setRequiredContainerApplication(IGiKbSecApp argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerApplication", 1, "argObj");
		}
		else {
			setRequiredClusterId(argObj.getRequiredClusterId());
			setRequiredSecAppId(argObj.getRequiredSecAppId());
		}
	}

	@Override
	public int getRequiredSecAppId() {
		return(requiredSecAppId);
	}

	@Override
	public void setRequiredSecAppId( int value ) {
		if( value < IGiKbPubSecForm.SECAPPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredSecAppId",
				1,
				"value",
				value,
				IGiKbPubSecForm.SECAPPID_MIN_VALUE );
		}
		requiredSecAppId = value;
	}

	@Override
	public String getRequiredJEEServletMapName() {
		return(requiredJEEServletMapName);
	}

	public void setRequiredJEEServletMapName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredJEEServletMapName",
				1,
				"value" );
		}
		else if( value.length() > 192 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredJEEServletMapName",
				1,
				"value.length()",
				value.length(),
				192 );
		}
		requiredJEEServletMapName = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbSecForm rhs ) {
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecFormH rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecFormHPKey ) {
			IGiKbSecFormHPKey rhs = (IGiKbSecFormHPKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecFormByClusterIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecFormBySecAppIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecFormByUJEEServletIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecForm rhs ) {
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecFormH rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecFormHPKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecFormByClusterIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecFormBySecAppIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecFormByUJEEServletIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubSecForm rhs ) {
			if( ! getCreatedByUserId().equals( rhs.getCreatedByUserId() ) ) {
				return( false );
			}
			if( ! getCreatedAt().equals( rhs.getCreatedAt() ) ) {
				return( false );
			}
			if( ! getUpdatedByUserId().equals( rhs.getUpdatedByUserId() ) ) {
				return( false );
			}
			if( ! getUpdatedAt().equals( rhs.getUpdatedAt() ) ) {
				return( false );
			}
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubSecFormH rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubSecFormHPKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecFormByClusterIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecFormBySecAppIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbSecFormByUJEEServletIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredJEEServletMapName() != null ) {
				if( rhs.getRequiredJEEServletMapName() != null ) {
					if( ! getRequiredJEEServletMapName().equals( rhs.getRequiredJEEServletMapName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredJEEServletMapName() != null ) {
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
		hashCode = hashCode + getCreatedByUserId().hashCode();
		hashCode = hashCode + getCreatedAt().hashCode();
		hashCode = hashCode + getUpdatedByUserId().hashCode();
		hashCode = hashCode + getUpdatedAt().hashCode();
		hashCode = hashCode + (int)( getRequiredClusterId() );
		hashCode = hashCode + getRequiredSecFormId();
		hashCode = hashCode + getRequiredSecAppId();
		if( getRequiredJEEServletMapName() != null ) {
			hashCode = hashCode + getRequiredJEEServletMapName().hashCode();
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbSecForm rhs ) {
			cmp = 0;
			{
				cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbSecFormHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbSecFormH rhs ) {
			cmp = 0;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbSecFormByClusterIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbSecFormBySecAppIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbSecFormByUJEEServletIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
				return( -1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecForm rhs ) {
			cmp = 0;
			{
				cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
				return( -1 );
			}
			return( 0 );
 		}
		else if( obj instanceof IGiKbProtSecFormHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecFormH rhs ) {
			cmp = 0;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecFormByClusterIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecFormBySecAppIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecFormByUJEEServletIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
				return( -1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecForm rhs ) {
			cmp = 0;
			{
				cmp = getCreatedByUserId().compareTo( rhs.getCreatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getCreatedAt().compareTo( rhs.getCreatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedByUserId().compareTo( rhs.getUpdatedByUserId() );
				if( cmp != 0 ) {
					return( cmp );
				}

				cmp = getUpdatedAt().compareTo( rhs.getUpdatedAt() );
				if( cmp != 0 ) {
					return( cmp );
				}
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecFormHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecFormH rhs ) {
			cmp = 0;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
				return( -1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecFormByClusterIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecFormBySecAppIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecFormByUJEEServletIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
				return( 1 );
			}
			if (getRequiredJEEServletMapName() != null) {
				if (rhs.getRequiredJEEServletMapName() != null) {
					cmp = getRequiredJEEServletMapName().compareTo( rhs.getRequiredJEEServletMapName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredJEEServletMapName() != null) {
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
	public void set( IGiKbSecForm src ) {
		setSecForm( src );
	}

	@Override
	public void setSecForm( IGiKbSecForm src ) {
		setRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecFormId(src.getRequiredSecFormId());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setRequiredContainerApplication(src.getRequiredContainerApplication());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredJEEServletMapName(src.getRequiredJEEServletMapName());
	}

	@Override
	public void set( IGiKbSecFormH src ) {
		setSecForm( src );
	}

	@Override
	public void setSecForm( IGiKbSecFormH src ) {
		setRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecFormId(src.getRequiredSecFormId());
		setRequiredContainerApplication(src.getRequiredContainerApplication());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredJEEServletMapName(src.getRequiredJEEServletMapName());
	}

	@Override
	public void set( IGiKbProtSecForm src ) {
		setSecForm( src );
	}

	@Override
	public void setSecForm( IGiKbProtSecForm src ) {
		setRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecFormId(src.getRequiredSecFormId());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setRequiredContainerApplication(src.getRequiredContainerApplication());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredJEEServletMapName(src.getRequiredJEEServletMapName());
	}

	@Override
	public void set( IGiKbProtSecFormH src ) {
		setSecForm( src );
	}

	@Override
	public void setSecForm( IGiKbProtSecFormH src ) {
		setRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecFormId(src.getRequiredSecFormId());
		setRequiredContainerApplication(src.getRequiredContainerApplication());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredJEEServletMapName(src.getRequiredJEEServletMapName());
	}

	@Override
	public void set( IGiKbPubSecForm src ) {
		setSecForm( src );
	}

	@Override
	public void setSecForm( IGiKbPubSecForm src ) {
		setRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecFormId(src.getRequiredSecFormId());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setRequiredContainerApplication(src.getRequiredContainerApplication());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredJEEServletMapName(src.getRequiredJEEServletMapName());
	}

	@Override
	public void set( IGiKbPubSecFormH src ) {
		setSecForm( src );
	}

	@Override
	public void setSecForm( IGiKbPubSecFormH src ) {
		setRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecFormId(src.getRequiredSecFormId());
		setRequiredContainerApplication(src.getRequiredContainerApplication());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredJEEServletMapName(src.getRequiredJEEServletMapName());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredClusterId=" + "\"" + Long.toString( getRequiredClusterId() ) + "\""
			+ " RequiredSecFormId=" + "\"" + Integer.toString( getRequiredSecFormId() ) + "\""
			+ " RequiredSecAppId=" + "\"" + Integer.toString( getRequiredSecAppId() ) + "\""
			+ " RequiredJEEServletMapName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredJEEServletMapName() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbBuffSecForm" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
