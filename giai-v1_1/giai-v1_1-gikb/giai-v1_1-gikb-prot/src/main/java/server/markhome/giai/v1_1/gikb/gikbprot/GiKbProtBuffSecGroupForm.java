// Description: Java 17 implJustProtementation of a SecGroupForm buffer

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

public class GiKbProtBuffSecGroupForm
	implements IGiKbProtSecGroupForm, Comparable<Object>, Serializable
{
	protected IGiKbProtSecGroupFormPKey pkey = new GiKbProtBuffSecGroupFormPKey();
	protected int requiredRevision;
	protected CFDbKeyHash256 createdByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_CREATED_BY);
	protected CFDbKeyHash256 createdBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);
	protected LocalDateTime createdAt = LocalDateTime.now();
	protected CFDbKeyHash256 updatedByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_UPDATED_BY);
	protected CFDbKeyHash256 updatedBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);
	protected LocalDateTime updatedAt = LocalDateTime.now();
	protected int requiredSecGroupId;
	protected int requiredSecAppId;
	protected int requiredSecFormId;

	public GiKbProtBuffSecGroupForm() {
		pkey = new GiKbProtBuffSecGroupFormPKey();
		requiredSecGroupId = IGiKbPubSecGroupForm.SECGROUPID_INIT_VALUE;
		requiredSecAppId = IGiKbPubSecGroupForm.SECAPPID_INIT_VALUE;
		requiredSecFormId = IGiKbPubSecGroupForm.SECFORMID_INIT_VALUE;
	}

	@Override
	public IGiKbProtSecGroupFormPKey getPKey() {
		return(pkey);
	}

	@Override
	public void setPKey(IGiKbProtSecGroupFormPKey pkey ) {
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
		if( value < IGiKbPubSecGroupForm.CLUSTERID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredClusterId",
				1,
				"value",
				value,
				IGiKbPubSecGroupForm.CLUSTERID_MIN_VALUE );
		}
		getPKey().setRequiredClusterId(value);
	}

	@Override
	public long getRequiredSecGroupFormId() {
		return(getPKey().getRequiredSecGroupFormId());
	}

	@Override
	public void setRequiredSecGroupFormId( long value ) {
		if( value < IGiKbPubSecGroupForm.SECGROUPFORMID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredSecGroupFormId",
				1,
				"value",
				value,
				IGiKbPubSecGroupForm.SECGROUPFORMID_MIN_VALUE );
		}
		getPKey().setRequiredSecGroupFormId(value);
	}

	@Override
	public IGiKbProtCluster getRequiredOwnerCluster(long argClusterId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerCluster", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtClusterTable targetTable = targetBackingGiKb.getTableCluster();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredOwnerCluster", 0, "IGiKbProtSchema.getBackingGiKb().getTableCluster()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId()));
	}

	@Override
	public void setRequiredOwnerCluster(long argClusterId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerCluster-args", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtClusterTable targetTable = targetBackingGiKb.getTableCluster();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerCluster", 0, "IGiKbSchema.getBackingGiKb().getTableCluster()");
		}
		IGiKbProtCluster found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId);
		if (found == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerCluster-args", 0, "found");
		}
		else if (found instanceof IGiKbProtCluster) || (found instanceof IGiKbProtCluster) || (found instanceof IGiKbPubCluster)) {
			super.setRequiredOwnerCluster(argClusterId);
		requiredClusterId = argClusterId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setRequiredOwnerCluster-args", "found", found, "IGiKbProtClusterIGiKbProtClusterIGiKbPubCluster");
		}
	}

	@Override
	public void setRequiredOwnerCluster(IGiKbProtCluster argObj) {

		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerCluster", 1, "argObj");
		}
		else {
			setJustProtRequiredClusterId(argObj.getRequiredId());
		}
	}

	@Override
	public void setRequiredOwnerCluster(IGiKbPubCluster argObj) {

		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerCluster", 1, "argObj");
		}
		else {
			setJustProtRequiredClusterId(argObj.getRequiredId());
		}
	}

	@Override
	public CFDbKeyHash256 getCreatedByUserId() {
		return( createdByUserId );
	}

	@Override
	public void setJustProtCreatedByUserId( CFDbKeyHash256 value ) {
		createdByUserId = value;
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( createdAt );
	}

	@Override
	public void setJustProtCreatedAt( LocalDateTime value ) {
		createdAt = value;
	}

	@Override
	public CFDbKeyHash256 getUpdatedByUserId() {
		return( updatedByUserId );
	}

	@Override
	public void setJustProtUpdatedByUserId( CFDbKeyHash256 value ) {
		updatedByUserId = value;
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( updatedAt );
	}

	@Override
	public void setJustProtUpdatedAt( LocalDateTime value ) {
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
		return( IGiKbProtSecGroupForm.CLASS_CODE );
	}

	@Override
	public IGiKbProtSecGroup getRequiredContainerGroup(long argClusterId,
		int argSecGroupId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerGroup", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtSecGroupTable targetTable = targetBackingGiKb.getTableSecGroup();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredContainerGroup", 0, "IGiKbProtSchema.getBackingGiKb().getTableSecGroup()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecGroupId()));
	}

	@Override
	public void setRequiredContainerGroup(long argClusterId,
		int argSecGroupId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGroup-args", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtSecGroupTable targetTable = targetBackingGiKb.getTableSecGroup();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGroup", 0, "IGiKbSchema.getBackingGiKb().getTableSecGroup()");
		}
		IGiKbProtSecGroup found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId, argSecGroupId);
		if (found == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGroup-args", 0, "found");
		}
		else if (found instanceof IGiKbProtSecGroup) || (found instanceof IGiKbProtSecGroup) || (found instanceof IGiKbPubSecGroup)) {
			super.setRequiredContainerGroup(argClusterId, argSecGroupId);
		requiredClusterId = argClusterId;
		requiredSecGroupId = argSecGroupId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setRequiredContainerGroup-args", "found", found, "IGiKbProtSecGroupIGiKbProtSecGroupIGiKbPubSecGroup");
		}
	}

	@Override
	public void setRequiredContainerGroup(IGiKbProtSecGroup argObj) {

		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerGroup", 1, "argObj");
		}
		else {
			setJustProtRequiredClusterId(argObj.getRequiredClusterId());
			setJustProtRequiredSecGroupId(argObj.getRequiredSecGroupId());
		}
	}

	@Override
	public void setRequiredContainerGroup(IGiKbPubSecGroup argObj) {

		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerGroup", 1, "argObj");
		}
		else {
			setJustProtRequiredClusterId(argObj.getRequiredClusterId());
			setJustProtRequiredSecGroupId(argObj.getRequiredSecGroupId());
		}
	}

	@Override
	public IGiKbProtSecApp getRequiredParentApp(long argClusterId,
		int argSecAppId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredParentApp", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtSecAppTable targetTable = targetBackingGiKb.getTableSecApp();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredParentApp", 0, "IGiKbProtSchema.getBackingGiKb().getTableSecApp()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecAppId()));
	}

	@Override
	public void setRequiredParentApp(long argClusterId,
		int argSecAppId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentApp-args", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtSecAppTable targetTable = targetBackingGiKb.getTableSecApp();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentApp", 0, "IGiKbSchema.getBackingGiKb().getTableSecApp()");
		}
		IGiKbProtSecApp found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId, argSecAppId);
		if (found == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentApp-args", 0, "found");
		}
		else if (found instanceof IGiKbProtSecApp) || (found instanceof IGiKbProtSecApp) || (found instanceof IGiKbPubSecApp)) {
			super.setRequiredParentApp(argClusterId, argSecAppId);
		requiredClusterId = argClusterId;
		requiredSecAppId = argSecAppId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setRequiredParentApp-args", "found", found, "IGiKbProtSecAppIGiKbProtSecAppIGiKbPubSecApp");
		}
	}

	@Override
	public void setRequiredParentApp(IGiKbProtSecApp argObj) {

		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setParentApp", 1, "argObj");
		}
		else {
			setJustProtRequiredClusterId(argObj.getRequiredClusterId());
			setJustProtRequiredSecAppId(argObj.getRequiredSecAppId());
		}
	}

	@Override
	public void setRequiredParentApp(IGiKbPubSecApp argObj) {

		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setParentApp", 1, "argObj");
		}
		else {
			setJustProtRequiredClusterId(argObj.getRequiredClusterId());
			setJustProtRequiredSecAppId(argObj.getRequiredSecAppId());
		}
	}

	@Override
	public IGiKbProtSecForm getRequiredParentForm(long argClusterId,
		int argSecFormId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredParentForm", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtSecFormTable targetTable = targetBackingGiKb.getTableSecForm();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredParentForm", 0, "IGiKbProtSchema.getBackingGiKb().getTableSecForm()");
		}
		return(targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredClusterId(), getRequiredSecFormId()));
	}

	@Override
	public void setRequiredParentForm(long argClusterId,
		int argSecFormId) {
		IGiKbProtSchema targetBackingGiKb = IGiKbProtSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentForm-args", 0, "IGiKbProtSchema.getBackingGiKb()");
		}
		IGiKbProtSecFormTable targetTable = targetBackingGiKb.getTableSecForm();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentForm", 0, "IGiKbSchema.getBackingGiKb().getTableSecForm()");
		}
		IGiKbProtSecForm found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId, argSecFormId);
		if (found == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentForm-args", 0, "found");
		}
		else if (found instanceof IGiKbProtSecForm) || (found instanceof IGiKbProtSecForm) || (found instanceof IGiKbPubSecForm)) {
			super.setRequiredParentForm(argClusterId, argSecFormId);
		requiredClusterId = argClusterId;
		requiredSecFormId = argSecFormId;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setRequiredParentForm-args", "found", found, "IGiKbProtSecFormIGiKbProtSecFormIGiKbPubSecForm");
		}
	}

	@Override
	public void setRequiredParentForm(IGiKbProtSecForm argObj) {

		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setParentForm", 1, "argObj");
		}
		else {
			setJustProtRequiredClusterId(argObj.getRequiredClusterId());
			setJustProtRequiredSecFormId(argObj.getRequiredSecFormId());
		}
	}

	@Override
	public void setRequiredParentForm(IGiKbPubSecForm argObj) {

		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setParentForm", 1, "argObj");
		}
		else {
			setJustProtRequiredClusterId(argObj.getRequiredClusterId());
			setJustProtRequiredSecFormId(argObj.getRequiredSecFormId());
		}
	}

	@Override
	public int getRequiredSecGroupId() {
		return(requiredSecGroupId);
	}

	@Override
	public void setRequiredSecGroupId( int value ) {
		if( value < IGiKbPubSecGroupForm.SECGROUPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredSecGroupId",
				1,
				"value",
				value,
				IGiKbPubSecGroupForm.SECGROUPID_MIN_VALUE );
		}
		requiredSecGroupId = value;
	}

	@Override
	public int getRequiredSecAppId() {
		return(requiredSecAppId);
	}

	@Override
	public void setRequiredSecAppId( int value ) {
		if( value < IGiKbPubSecGroupForm.SECAPPID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredSecAppId",
				1,
				"value",
				value,
				IGiKbPubSecGroupForm.SECAPPID_MIN_VALUE );
		}
		requiredSecAppId = value;
	}

	@Override
	public int getRequiredSecFormId() {
		return(requiredSecFormId);
	}

	@Override
	public void setRequiredSecFormId( int value ) {
		if( value < IGiKbPubSecGroupForm.SECFORMID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredSecFormId",
				1,
				"value",
				value,
				IGiKbPubSecGroupForm.SECFORMID_MIN_VALUE );
		}
		requiredSecFormId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbProtSecGroupForm rhs ) {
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
			if( getRequiredSecGroupFormId() != rhs.getRequiredSecGroupFormId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormH rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupFormId() != rhs.getRequiredSecGroupFormId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormHPKey ) {
			IGiKbProtSecGroupFormHPKey rhs = (IGiKbProtSecGroupFormHPKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupFormId() != rhs.getRequiredSecGroupFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByClusterIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByGroupIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByAppIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByFormIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByUFormIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubSecGroupForm rhs ) {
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
			if( getRequiredSecGroupFormId() != rhs.getRequiredSecGroupFormId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubSecGroupFormH rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupFormId() != rhs.getRequiredSecGroupFormId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubSecGroupFormHPKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupFormId() != rhs.getRequiredSecGroupFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByClusterIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByGroupIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByAppIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByFormIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByUFormIdxKey rhs ) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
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
		int hashCode = 0;
		hashCode = hashCode + getCreatedByUserId().hashCode();
		hashCode = hashCode + getCreatedAt().hashCode();
		hashCode = hashCode + getUpdatedByUserId().hashCode();
		hashCode = hashCode + getUpdatedAt().hashCode();
		hashCode = hashCode + (int)( getRequiredClusterId() );
		hashCode = hashCode + (int)( getRequiredSecGroupFormId() );
		hashCode = hashCode + getRequiredSecGroupId();
		hashCode = hashCode + getRequiredSecAppId();
		hashCode = hashCode + getRequiredSecFormId();
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbProtSecGroupForm rhs ) {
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
			if( getRequiredSecGroupFormId() < rhs.getRequiredSecGroupFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupFormId() > rhs.getRequiredSecGroupFormId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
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
		else if( obj instanceof IGiKbProtSecGroupFormHPKey rhs ) {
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
			if( getRequiredSecGroupFormId() < rhs.getRequiredSecGroupFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupFormId() > rhs.getRequiredSecGroupFormId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecGroupFormH rhs ) {
			cmp = 0;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupFormId() < rhs.getRequiredSecGroupFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupFormId() > rhs.getRequiredSecGroupFormId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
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
		else if( obj instanceof IGiKbProtSecGroupFormByClusterIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByGroupIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByAppIdxKey rhs ) {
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
		else if( obj instanceof IGiKbProtSecGroupFormByFormIdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtSecGroupFormByUFormIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecGroupForm rhs ) {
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
			if( getRequiredSecGroupFormId() < rhs.getRequiredSecGroupFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupFormId() > rhs.getRequiredSecGroupFormId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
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
		else if( obj instanceof IGiKbPubSecGroupFormHPKey rhs ) {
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
			if( getRequiredSecGroupFormId() < rhs.getRequiredSecGroupFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupFormId() > rhs.getRequiredSecGroupFormId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecGroupFormH rhs ) {
			cmp = 0;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupFormId() < rhs.getRequiredSecGroupFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupFormId() > rhs.getRequiredSecGroupFormId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredSecAppId() < rhs.getRequiredSecAppId() ) {
				return( -1 );
			}
			else if( getRequiredSecAppId() > rhs.getRequiredSecAppId() ) {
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
		else if( obj instanceof IGiKbPubSecGroupFormByClusterIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecGroupFormByGroupIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecGroupFormByAppIdxKey rhs ) {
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
		else if( obj instanceof IGiKbPubSecGroupFormByFormIdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubSecGroupFormByUFormIdxKey rhs ) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGroupId() < rhs.getRequiredSecGroupId() ) {
				return( -1 );
			}
			else if( getRequiredSecGroupId() > rhs.getRequiredSecGroupId() ) {
				return( 1 );
			}
			if( getRequiredSecFormId() < rhs.getRequiredSecFormId() ) {
				return( -1 );
			}
			else if( getRequiredSecFormId() > rhs.getRequiredSecFormId() ) {
				return( 1 );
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
	public void set( IGiKbProtSecGroupForm src ) {
		setJustProtSecGroupForm( src );
	}

	@Override
	public void setSecGroupForm( IGiKbProtSecGroupForm src ) {
		setJustProtRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setJustProtRequiredClusterId(src.getRequiredClusterId());
		setJustProtRequiredSecGroupFormId(src.getRequiredSecGroupFormId());
		setJustProtRequiredRevision( src.getRequiredRevision() );
		setJustProtCreatedByUserId( src.getCreatedByUserId() );
		setJustProtCreatedAt( src.getCreatedAt() );
		setJustProtUpdatedByUserId( src.getUpdatedByUserId() );
		setJustProtUpdatedAt( src.getUpdatedAt() );
		setJustProtRequiredContainerGroup(src.getRequiredContainerGroup());
		setJustProtRequiredParentApp(src.getRequiredParentApp());
		setJustProtRequiredParentForm(src.getRequiredParentForm());
		setJustProtRequiredSecGroupId(src.getRequiredSecGroupId());
		setJustProtRequiredSecAppId(src.getRequiredSecAppId());
		setJustProtRequiredSecFormId(src.getRequiredSecFormId());
	}

	@Override
	public void set( IGiKbProtSecGroupFormH src ) {
		setJustProtSecGroupForm( src );
	}

	@Override
	public void setSecGroupForm( IGiKbProtSecGroupFormH src ) {
		setJustProtRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setJustProtRequiredClusterId(src.getRequiredClusterId());
		setJustProtRequiredSecGroupFormId(src.getRequiredSecGroupFormId());
		setJustProtRequiredContainerGroup(src.getRequiredContainerGroup());
		setJustProtRequiredParentApp(src.getRequiredParentApp());
		setJustProtRequiredParentForm(src.getRequiredParentForm());
		setJustProtRequiredSecGroupId(src.getRequiredSecGroupId());
		setJustProtRequiredSecAppId(src.getRequiredSecAppId());
		setJustProtRequiredSecFormId(src.getRequiredSecFormId());
	}

	@Override
	public void set( IGiKbPubSecGroupForm src ) {
		setJustProtSecGroupForm( src );
	}

	@Override
	public void setSecGroupForm( IGiKbPubSecGroupForm src ) {
		setJustProtRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setJustProtRequiredClusterId(src.getRequiredClusterId());
		setJustProtRequiredSecGroupFormId(src.getRequiredSecGroupFormId());
		setJustProtRequiredRevision( src.getRequiredRevision() );
		setJustProtCreatedByUserId( src.getCreatedByUserId() );
		setJustProtCreatedAt( src.getCreatedAt() );
		setJustProtUpdatedByUserId( src.getUpdatedByUserId() );
		setJustProtUpdatedAt( src.getUpdatedAt() );
		setJustProtRequiredContainerGroup(src.getRequiredContainerGroup());
		setJustProtRequiredParentApp(src.getRequiredParentApp());
		setJustProtRequiredParentForm(src.getRequiredParentForm());
		setJustProtRequiredSecGroupId(src.getRequiredSecGroupId());
		setJustProtRequiredSecAppId(src.getRequiredSecAppId());
		setJustProtRequiredSecFormId(src.getRequiredSecFormId());
	}

	@Override
	public void set( IGiKbPubSecGroupFormH src ) {
		setJustProtSecGroupForm( src );
	}

	@Override
	public void setSecGroupForm( IGiKbPubSecGroupFormH src ) {
		setJustProtRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setJustProtRequiredClusterId(src.getRequiredClusterId());
		setJustProtRequiredSecGroupFormId(src.getRequiredSecGroupFormId());
		setJustProtRequiredContainerGroup(src.getRequiredContainerGroup());
		setJustProtRequiredParentApp(src.getRequiredParentApp());
		setJustProtRequiredParentForm(src.getRequiredParentForm());
		setJustProtRequiredSecGroupId(src.getRequiredSecGroupId());
		setJustProtRequiredSecAppId(src.getRequiredSecAppId());
		setJustProtRequiredSecFormId(src.getRequiredSecFormId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment()
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\"" + "\"" + Long.toString( getRequiredClusterId() ) + "\"" + "\"" + Long.toString( getRequiredSecGroupFormId() ) + "\"" + "\"" + Integer.toString( getRequiredSecGroupId() ) + "\"" + "\"" + Integer.toString( getRequiredSecAppId() ) + "\"" + "\"" + Integer.toString( getRequiredSecFormId() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbProtBuffSecGroupForm" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
