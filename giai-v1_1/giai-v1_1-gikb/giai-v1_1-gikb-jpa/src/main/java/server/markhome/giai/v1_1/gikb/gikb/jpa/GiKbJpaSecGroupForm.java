// Description: Java 25 JPA implementation of a SecGroupForm entity definition object.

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

@Entity
@Table(
	name = "SecGrpFrm", schema = "GiKb11",
	indexes = {
		@Index(name = "SecGroupFormIdIdx", columnList = "ClusId, SecGrpFrmId", unique = true),
		@Index(name = "SecGroupFormClusterIdx", columnList = "ClusId", unique = false),
		@Index(name = "SecGroupFormGroupIdx", columnList = "ClusId, SecGrpId", unique = false),
		@Index(name = "SecGroupFormAppIdx", columnList = "ClusId, SecAppId", unique = false),
		@Index(name = "SecGroupFormFormIdx", columnList = "ClusId, SecFrmId", unique = false),
		@Index(name = "SecGroupFormUFormIdx", columnList = "ClusId, SecGrpId, SecFrmId", unique = true),
		@Index(name = "SecGroupFormClusterIdxCluster", columnList = "ClusIdCluster", unique = false),
		@Index(name = "SecGroupFormGroupIdxGroup", columnList = "ClusIdGroup, SecGrpIdGroup", unique = false),
		@Index(name = "SecGroupFormAppIdxApp", columnList = "ClusIdApp, SecAppIdApp", unique = false),
		@Index(name = "SecGroupFormFormIdxForm", columnList = "ClusIdForm, SecFrmIdForm", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaSecGroupForm
	implements Comparable<Object>,
		IGiKbSecGroupForm,
		Serializable
{
	// Embedded id's are package-accessible so that the Repository can dereference the attributes of the primary key
	@AttributeOverrides({
		@AttributeOverride(name="ClusId", column = @Column( name="ClusId", nullable=false ) ),
		@AttributeOverride(name="SecGrpFrmId", column = @Column( name="SecGrpFrmId", nullable=false ) )
	})
	@EmbeddedId
	GiKbJpaSecGroupFormPKey pkey = new GiKbJpaSecGroupFormPKey();
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="ClusIdCluster", referencedColumnName="Id" )
	protected GiKbJpaCluster requiredOwnerCluster;
	protected int requiredRevision;

	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumns({
		@JoinColumn( name="ClusId", referencedColumnName="ClusterId" ),
		@JoinColumn( name="SecGrpId", referencedColumnName="SecGroupId" )
	})
	protected GiKbJpaSecGroup requiredContainerGroup;
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumns({
		@JoinColumn( name="ClusId", referencedColumnName="ClusterId" ),
		@JoinColumn( name="SecAppId", referencedColumnName="SecAppId" )
	})
	protected GiKbJpaSecApp requiredParentApp;
	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumns({
		@JoinColumn( name="ClusId", referencedColumnName="ClusterId" ),
		@JoinColumn( name="SecFrmId", referencedColumnName="SecFormId" )
	})
	protected GiKbJpaSecForm requiredParentForm;

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column = @Column( name="CreatedByUserId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 createdByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_CREATED_BY);

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column = @Column( name="CreatedBySessionId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 createdBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);

	@Column(name="CreatedAt", nullable=false)
	protected LocalDateTime createdAt = LocalDateTime.now();

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column= @Column( name="UpdatedByUserId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 updatedByUserId = CFDbKeyHash256.fromHex(IGiKbPubSecUser.S_INIT_UPDATED_BY);

	@AttributeOverrides({
		@AttributeOverride( name="bytes", column= @Column( name="UpdatedBySessionId", nullable=false, length=CFDbKeyHash256.HASH_LENGTH ) )
	})
	protected CFDbKeyHash256 updatedBySessionId = CFDbKeyHash256.fromHex(IGiKbPubSecSession.S_SECSESSIONID_INIT_VALUE);

	@Column(name="UpdatedAt", nullable=false)
	protected LocalDateTime updatedAt = LocalDateTime.now();
	@Column( name="SecGrpId", nullable=false )
	protected int requiredSecGroupId;
	@Column( name="SecAppId", nullable=false )
	protected int requiredSecAppId;
	@Column( name="SecFrmId", nullable=false )
	protected int requiredSecFormId;

	public GiKbJpaSecGroupForm() {
		pkey = new GiKbJpaSecGroupFormPKey();
		requiredSecGroupId = IGiKbPubSecGroupForm.SECGROUPID_INIT_VALUE;
		requiredSecAppId = IGiKbPubSecGroupForm.SECAPPID_INIT_VALUE;
		requiredSecFormId = IGiKbPubSecGroupForm.SECFORMID_INIT_VALUE;
	}

	@Override
	public int getClassCode() {
		return( IGiKbSecGroupForm.CLASS_CODE );
	}

	@Override
	public IGiKbCluster getRequiredOwnerCluster() {
		return(requiredOwnerCluster);
	}

	@Override
	public void setRequiredOwnerCluster(IGiKbCluster argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setOwnerCluster", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaCluster) {
			requiredOwnerCluster = (GiKbJpaCluster)argObj;
			if (requiredOwnerCluster != null) {
				getPKey().setRequiredClusterId(requiredOwnerCluster.getRequiredId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOwnerCluster", "argObj", argObj, "GiKbJpaCluster");
		}
	
	}

	@Override
	public void setRequiredOwnerCluster(IGiKbProtCluster argObj) {
		setRequiredOwnerCluster(argObj.getRequiredId());
	}

	@Override
	public void setRequiredOwnerCluster(IGiKbPubCluster argObj) {
		setRequiredOwnerCluster(argObj.getRequiredId());
	}

	@Override
	public void setRequiredOwnerCluster(long argClusterId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerCluster", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbClusterTable targetTable = targetBackingSchema.getTableCluster();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredOwnerCluster", 0, "IGiKbSchema.getBackingGiKb().getTableCluster()");
		}
		IGiKbCluster targetRec = targetTable.readDerivedByIdIdx(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId);
		setRequiredOwnerCluster(targetRec);
	}

	@Override
	public IGiKbSecGroup getRequiredContainerGroup() {
		return(requiredContainerGroup);
	}

	@Override
	public void setRequiredContainerGroup(IGiKbSecGroup argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setContainerGroup", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaSecGroup) {
			requiredContainerGroup = (GiKbJpaSecGroup)argObj;
			if (requiredContainerGroup != null) {
				getPKey().setRequiredClusterId(requiredContainerGroup.getRequiredClusterId());
				getPKey().setRequiredSecGroupId(requiredContainerGroup.getRequiredSecGroupId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setContainerGroup", "argObj", argObj, "GiKbJpaSecGroup");
		}
	}

	@Override
	public void setRequiredContainerGroup(IGiKbProtSecGroup argObj) {
		setRequiredContainerGroup(argObj.getRequiredClusterId(),
			argObj.getRequiredSecGroupId());
	}

	@Override
	public void setRequiredContainerGroup(IGiKbPubSecGroup argObj) {
		setRequiredContainerGroup(argObj.getRequiredClusterId(),
			argObj.getRequiredSecGroupId());
	}

	@Override
	public void setRequiredContainerGroup(long argClusterId,
		int argSecGroupId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGroup", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecGroupTable targetTable = targetBackingSchema.getTableSecGroup();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredContainerGroup", 0, "IGiKbSchema.getBackingGiKb().getTableSecGroup()");
		}
		IGiKbSecGroup targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId, argSecGroupId);
		setRequiredContainerGroup(targetRec);
	}

	@Override
	public IGiKbSecApp getRequiredParentApp() {
		return(requiredParentApp);
	}

	@Override
	public void setRequiredParentApp(IGiKbSecApp argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setParentApp", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaSecApp) {
			requiredParentApp = (GiKbJpaSecApp)argObj;
			if (requiredParentApp != null) {
				getPKey().setRequiredClusterId(requiredParentApp.getRequiredClusterId());
				getPKey().setRequiredSecAppId(requiredParentApp.getRequiredSecAppId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setParentApp", "argObj", argObj, "GiKbJpaSecApp");
		}
	}

	@Override
	public void setRequiredParentApp(IGiKbProtSecApp argObj) {
		setRequiredParentApp(argObj.getRequiredClusterId(),
			argObj.getRequiredSecAppId());
	}

	@Override
	public void setRequiredParentApp(IGiKbPubSecApp argObj) {
		setRequiredParentApp(argObj.getRequiredClusterId(),
			argObj.getRequiredSecAppId());
	}

	@Override
	public void setRequiredParentApp(long argClusterId,
		int argSecAppId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentApp", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecAppTable targetTable = targetBackingSchema.getTableSecApp();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentApp", 0, "IGiKbSchema.getBackingGiKb().getTableSecApp()");
		}
		IGiKbSecApp targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId, argSecAppId);
		setRequiredParentApp(targetRec);
	}

	@Override
	public IGiKbSecForm getRequiredParentForm() {
		return(requiredParentForm);
	}

	@Override
	public void setRequiredParentForm(IGiKbSecForm argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setParentForm", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaSecForm) {
			requiredParentForm = (GiKbJpaSecForm)argObj;
			if (requiredParentForm != null) {
				getPKey().setRequiredClusterId(requiredParentForm.getRequiredClusterId());
				getPKey().setRequiredSecFormId(requiredParentForm.getRequiredSecFormId());
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setParentForm", "argObj", argObj, "GiKbJpaSecForm");
		}
	}

	@Override
	public void setRequiredParentForm(IGiKbProtSecForm argObj) {
		setRequiredParentForm(argObj.getRequiredClusterId(),
			argObj.getRequiredSecFormId());
	}

	@Override
	public void setRequiredParentForm(IGiKbPubSecForm argObj) {
		setRequiredParentForm(argObj.getRequiredClusterId(),
			argObj.getRequiredSecFormId());
	}

	@Override
	public void setRequiredParentForm(long argClusterId,
		int argSecFormId) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentForm", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbSecFormTable targetTable = targetBackingSchema.getTableSecForm();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredParentForm", 0, "IGiKbSchema.getBackingGiKb().getTableSecForm()");
		}
		IGiKbSecForm targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argClusterId, argSecFormId);
		setRequiredParentForm(targetRec);
	}

	@Override
	public CFDbKeyHash256 getCreatedByUserId() {
		return( createdByUserId );
	}

	@Override
	public void setCreatedByUserId( CFDbKeyHash256 value ) {
		if (value == null || value.isNull()) {
			throw new CFNullArgumentException(getClass(), "setCreatedByUserId", 1, "value");
		}
		createdByUserId = value;
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( createdAt );
	}

	@Override
	public void setCreatedAt( LocalDateTime value ) {
		if (value == null) {
			throw new CFNullArgumentException(getClass(), "setCreatedAt", 1, "value");
		}
		createdAt = value;
	}

	@Override
	public CFDbKeyHash256 getUpdatedByUserId() {
		return( updatedByUserId );
	}

	@Override
	public void setUpdatedByUserId( CFDbKeyHash256 value ) {
		if (value == null || value.isNull()) {
			throw new CFNullArgumentException(getClass(), "setUpdatedByUserId", 1, "value");
		}
		updatedByUserId = value;
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( updatedAt );
	}

	@Override
	public void setUpdatedAt( LocalDateTime value ) {
		if (value == null) {
			throw new CFNullArgumentException(getClass(), "setUpdatedAt", 1, "value");
		}
		updatedAt = value;
	}

	@Override
	public IGiKbSecGroupFormPKey getPKey() {
		return pkey;
	}

	@Override
	public void setPKey(IGiKbSecGroupFormPKey pkey ) {
		if (pkey == null) {
			throw new CFNullArgumentException(getClass(), "setPKey", 1, "pkey");
		}
		else if (!(pkey instanceof GiKbJpaSecGroupFormPKey)) {
			throw new CFUnsupportedClassException(getClass(), "setPKey", "pkey", pkey, "GiKbJpaSecGroupFormPKey");
		}
		this.pkey = (GiKbJpaSecGroupFormPKey)pkey;
	}

	@Override
	public long getRequiredClusterId() {
		return( pkey.getRequiredClusterId() );
	}

	@Override
	public void setRequiredClusterId( long requiredClusterId ) {
		pkey.setRequiredClusterId( requiredClusterId );
	}

	@Override
	public long getRequiredSecGroupFormId() {
		return( pkey.getRequiredSecGroupFormId() );
	}

	@Override
	public void setRequiredSecGroupFormId( long requiredSecGroupFormId ) {
		pkey.setRequiredSecGroupFormId( requiredSecGroupFormId );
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
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbSecGroupForm) {
			IGiKbSecGroupForm rhs = (IGiKbSecGroupForm)obj;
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
		else if (obj instanceof IGiKbSecGroupFormH) {
			IGiKbSecGroupFormH rhs = (IGiKbSecGroupFormH)obj;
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
		else if (obj instanceof IGiKbSecGroupFormHPKey) {
			IGiKbSecGroupFormHPKey rhs = (IGiKbSecGroupFormHPKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupFormId() != rhs.getRequiredSecGroupFormId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecGroupFormByClusterIdxKey) {
			IGiKbSecGroupFormByClusterIdxKey rhs = (IGiKbSecGroupFormByClusterIdxKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecGroupFormByGroupIdxKey) {
			IGiKbSecGroupFormByGroupIdxKey rhs = (IGiKbSecGroupFormByGroupIdxKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGroupId() != rhs.getRequiredSecGroupId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecGroupFormByAppIdxKey) {
			IGiKbSecGroupFormByAppIdxKey rhs = (IGiKbSecGroupFormByAppIdxKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecAppId() != rhs.getRequiredSecAppId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecGroupFormByFormIdxKey) {
			IGiKbSecGroupFormByFormIdxKey rhs = (IGiKbSecGroupFormByFormIdxKey)obj;
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecFormId() != rhs.getRequiredSecFormId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecGroupFormByUFormIdxKey) {
			IGiKbSecGroupFormByUFormIdxKey rhs = (IGiKbSecGroupFormByUFormIdxKey)obj;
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
		int hashCode = getPKey().hashCode();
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
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbSecGroupForm) {
			IGiKbSecGroupForm rhs = (IGiKbSecGroupForm)obj;
			if (getPKey() == null) {
				if (rhs.getPKey() != null) {
					return( -1 );
				}
			}
			else {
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
		else if (obj instanceof IGiKbSecGroupFormHPKey) {
			IGiKbSecGroupFormHPKey rhs = (IGiKbSecGroupFormHPKey)obj;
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
		else if( obj instanceof IGiKbSecGroupFormH ) {
			IGiKbSecGroupFormH rhs = (IGiKbSecGroupFormH)obj;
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
		else if (obj instanceof IGiKbSecGroupFormByClusterIdxKey) {
			IGiKbSecGroupFormByClusterIdxKey rhs = (IGiKbSecGroupFormByClusterIdxKey)obj;
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecGroupFormByGroupIdxKey) {
			IGiKbSecGroupFormByGroupIdxKey rhs = (IGiKbSecGroupFormByGroupIdxKey)obj;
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
			return( 0 );
		}
		else if (obj instanceof IGiKbSecGroupFormByAppIdxKey) {
			IGiKbSecGroupFormByAppIdxKey rhs = (IGiKbSecGroupFormByAppIdxKey)obj;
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
			return( 0 );
		}
		else if (obj instanceof IGiKbSecGroupFormByFormIdxKey) {
			IGiKbSecGroupFormByFormIdxKey rhs = (IGiKbSecGroupFormByFormIdxKey)obj;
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
		else if (obj instanceof IGiKbSecGroupFormByUFormIdxKey) {
			IGiKbSecGroupFormByUFormIdxKey rhs = (IGiKbSecGroupFormByUFormIdxKey)obj;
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
	public void set( IGiKbSecGroupForm src ) {
		setSecGroupForm( src );
	}

	@Override
	public void setSecGroupForm( IGiKbSecGroupForm src ) {
		setRequiredOwnerCluster(src.getRequiredOwnerCluster());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecGroupFormId(src.getRequiredSecGroupFormId());
		setRequiredRevision( src.getRequiredRevision() );
		setCreatedByUserId( src.getCreatedByUserId() );
		setCreatedAt( src.getCreatedAt() );
		setUpdatedByUserId( src.getUpdatedByUserId() );
		setUpdatedAt( src.getUpdatedAt() );
		setRequiredContainerGroup(src.getRequiredContainerGroup());
		setRequiredParentApp(src.getRequiredParentApp());
		setRequiredParentForm(src.getRequiredParentForm());
		setRequiredSecGroupId(src.getRequiredSecGroupId());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredSecFormId(src.getRequiredSecFormId());
	}

	@Override
	public void set( IGiKbSecGroupFormH src ) {
		setSecGroupForm( src );
	}

	@Override
	public void setSecGroupForm( IGiKbSecGroupFormH src ) {
		setRequiredOwnerCluster(src.getRequiredClusterId());
		setRequiredClusterId(src.getRequiredClusterId());
		setRequiredSecGroupFormId(src.getRequiredSecGroupFormId());
		setRequiredContainerGroup(src.getRequiredClusterId(),
			src.getRequiredSecGroupId());
		setRequiredParentApp(src.getRequiredClusterId(),
			src.getRequiredSecAppId());
		setRequiredParentForm(src.getRequiredClusterId(),
			src.getRequiredSecFormId());
		setRequiredSecGroupId(src.getRequiredSecGroupId());
		setRequiredSecAppId(src.getRequiredSecAppId());
		setRequiredSecFormId(src.getRequiredSecFormId());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = pkey.getXmlAttrFragment() 
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredClusterId=" + "\"" + Long.toString( getRequiredClusterId() ) + "\""
			+ " RequiredSecGroupFormId=" + "\"" + Long.toString( getRequiredSecGroupFormId() ) + "\""
			+ " RequiredSecGroupId=" + "\"" + Integer.toString( getRequiredSecGroupId() ) + "\""
			+ " RequiredSecAppId=" + "\"" + Integer.toString( getRequiredSecAppId() ) + "\""
			+ " RequiredSecFormId=" + "\"" + Integer.toString( getRequiredSecFormId() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaSecGroupForm" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
