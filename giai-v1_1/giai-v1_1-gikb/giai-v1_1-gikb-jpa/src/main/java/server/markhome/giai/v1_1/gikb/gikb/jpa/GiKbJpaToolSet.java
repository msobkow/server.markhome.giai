// Description: Java 25 JPA implementation of a ToolSet entity definition object.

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
	name = "kbtoolset", schema = "GiKb11",
	indexes = {
		@Index(name = "ToolSetIdIdx", columnList = "Id", unique = true),
		@Index(name = "ToolSetName", columnList = "safe_name", unique = true),
		@Index(name = "ToolSetTool0Idx", columnList = "ToolId0", unique = false),
		@Index(name = "ToolSetTool1Idx", columnList = "ToolId1", unique = false),
		@Index(name = "ToolSetTool2Idx", columnList = "ToolId2", unique = false),
		@Index(name = "ToolSetTool3Idx", columnList = "ToolId3", unique = false),
		@Index(name = "ToolSetTool4Idx", columnList = "ToolId4", unique = false),
		@Index(name = "ToolSetTool5Idx", columnList = "ToolId5", unique = false),
		@Index(name = "ToolSetTool6Idx", columnList = "ToolId6", unique = false),
		@Index(name = "ToolSetTool7Idx", columnList = "ToolId7", unique = false),
		@Index(name = "ToolSetTool0IdxTool0", columnList = "ToolId0Tool0", unique = false),
		@Index(name = "ToolSetTool1IdxTool1", columnList = "ToolId1Tool1", unique = false),
		@Index(name = "ToolSetTool2IdxTool2", columnList = "ToolId2Tool2", unique = false),
		@Index(name = "ToolSetTool3IdxTool3", columnList = "ToolId3Tool3", unique = false),
		@Index(name = "ToolSetTool4IdxTool4", columnList = "ToolId4Tool4", unique = false),
		@Index(name = "ToolSetTool5IdxTool5", columnList = "ToolId5Tool5", unique = false),
		@Index(name = "ToolSetTool6IdxTool6", columnList = "ToolId6Tool6", unique = false),
		@Index(name = "ToolSetTool7IdxTool7", columnList = "ToolId7Tool7", unique = false)
	}
)
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaToolSet
	implements Comparable<Object>,
		IGiKbToolSet,
		Serializable
{
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="toolsetidgen")
	@SequenceGenerator(name = "toolsetidgen", allocationSize = 1, initialValue = 0, schema = "GiKb11")
	@Column( name="Id", nullable=false )
	protected short requiredId;
	protected int requiredRevision;

	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@JoinColumn( name="ToolId0Tool0", referencedColumnName="Id" )
	protected GiKbJpaTool requiredLookupTool0;
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumn( name="ToolId1Tool1", referencedColumnName="Id" )
	protected GiKbJpaTool optionalLookupTool1;
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumn( name="ToolId2Tool2", referencedColumnName="Id" )
	protected GiKbJpaTool optionalLookupTool2;
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumn( name="ToolId3Tool3", referencedColumnName="Id" )
	protected GiKbJpaTool optionalLookupTool3;
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumn( name="ToolId4Tool4", referencedColumnName="Id" )
	protected GiKbJpaTool optionalLookupTool4;
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumn( name="ToolId5Tool5", referencedColumnName="Id" )
	protected GiKbJpaTool optionalLookupTool5;
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumn( name="ToolId6Tool6", referencedColumnName="Id" )
	protected GiKbJpaTool optionalLookupTool6;
	@ManyToOne(fetch=FetchType.LAZY, optional=true)
	@JoinColumn( name="ToolId7Tool7", referencedColumnName="Id" )
	protected GiKbJpaTool optionalLookupTool7;

	@Column( name="safe_name", nullable=false, length=511 )
	protected String requiredName;
	@Column( name="Descr", nullable=true, length=255 )
	protected String optionalDescr;
	@Column( name="RevisionString", nullable=true, length=255 )
	protected String optionalRevisionString;
	@Column( name="IsSupported", nullable=false )
	protected boolean requiredIsSupported;
	@Column( name="Generate", nullable=false )
	protected boolean requiredGenerate;
	@Column( name="ToolId0", nullable=false )
	protected short requiredToolId0;
	@Column( name="ToolId1", nullable=true )
	protected Short optionalToolId1;
	@Column( name="ToolId2", nullable=true )
	protected Short optionalToolId2;
	@Column( name="ToolId3", nullable=true )
	protected Short optionalToolId3;
	@Column( name="ToolId4", nullable=true )
	protected Short optionalToolId4;
	@Column( name="ToolId5", nullable=true )
	protected Short optionalToolId5;
	@Column( name="ToolId6", nullable=true )
	protected Short optionalToolId6;
	@Column( name="ToolId7", nullable=true )
	protected Short optionalToolId7;

	public GiKbJpaToolSet() {
		requiredId = IGiKbPubToolSet.ID_INIT_VALUE;
		requiredName = IGiKbPubToolSet.NAME_INIT_VALUE;
		optionalDescr = null;
		optionalRevisionString = null;
		requiredIsSupported = IGiKbPubToolSet.ISSUPPORTED_INIT_VALUE;
		requiredGenerate = IGiKbPubToolSet.GENERATE_INIT_VALUE;
		requiredToolId0 = IGiKbPubToolSet.TOOLID0_INIT_VALUE;
		optionalToolId1 = null;
		optionalToolId2 = null;
		optionalToolId3 = null;
		optionalToolId4 = null;
		optionalToolId5 = null;
		optionalToolId6 = null;
		optionalToolId7 = null;
	}

	@Override
	public int getClassCode() {
		return( IGiKbToolSet.CLASS_CODE );
	}

	@Override
	public IGiKbTool getRequiredLookupTool0() {
		return(requiredLookupTool0);
	}

	@Override
	public void setRequiredLookupTool0(IGiKbTool argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setLookupTool0", 1, "argObj");
		}
		else if (argObj instanceof GiKbJpaTool) {
			requiredLookupTool0 = (GiKbJpaTool)argObj;
			if (requiredLookupTool0 != null) {
				requiredToolId0 = requiredLookupTool0.getRequiredId();
			}
			else {
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupTool0", "argObj", argObj, "GiKbJpaTool");
		}
	}

	@Override
	public void setRequiredLookupTool0(IGiKbProtTool argObj) {
		setRequiredLookupTool0(argObj.getRequiredId());
	}

	@Override
	public void setRequiredLookupTool0(IGiKbPubTool argObj) {
		setRequiredLookupTool0(argObj.getRequiredId());
	}

	@Override
	public void setRequiredLookupTool0(short argToolId0) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredLookupTool0", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingSchema.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredLookupTool0", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId0);
		setRequiredLookupTool0(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool1() {
		return(optionalLookupTool1);
	}

	@Override
	public void setOptionalLookupTool1(IGiKbTool argObj) {
		if(argObj == null) {
			optionalLookupTool1 = null;
		}
		else if (argObj instanceof GiKbJpaTool) {
			optionalLookupTool1 = (GiKbJpaTool)argObj;
			if (optionalLookupTool1 != null) {
				optionalToolId1 = optionalLookupTool1.getRequiredId();
			}
			else {
				optionalToolId1 = null;
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupTool1", "argObj", argObj, "GiKbJpaTool");
		}
	}

	@Override
	public void setOptionalLookupTool1(IGiKbProtTool argObj) {
		setOptionalLookupTool1(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool1(IGiKbPubTool argObj) {
		setOptionalLookupTool1(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool1(Short argToolId1) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool1", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingSchema.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool1", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId1);
		setOptionalLookupTool1(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool2() {
		return(optionalLookupTool2);
	}

	@Override
	public void setOptionalLookupTool2(IGiKbTool argObj) {
		if(argObj == null) {
			optionalLookupTool2 = null;
		}
		else if (argObj instanceof GiKbJpaTool) {
			optionalLookupTool2 = (GiKbJpaTool)argObj;
			if (optionalLookupTool2 != null) {
				optionalToolId2 = optionalLookupTool2.getRequiredId();
			}
			else {
				optionalToolId2 = null;
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupTool2", "argObj", argObj, "GiKbJpaTool");
		}
	}

	@Override
	public void setOptionalLookupTool2(IGiKbProtTool argObj) {
		setOptionalLookupTool2(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool2(IGiKbPubTool argObj) {
		setOptionalLookupTool2(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool2(Short argToolId2) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool2", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingSchema.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool2", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId2);
		setOptionalLookupTool2(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool3() {
		return(optionalLookupTool3);
	}

	@Override
	public void setOptionalLookupTool3(IGiKbTool argObj) {
		if(argObj == null) {
			optionalLookupTool3 = null;
		}
		else if (argObj instanceof GiKbJpaTool) {
			optionalLookupTool3 = (GiKbJpaTool)argObj;
			if (optionalLookupTool3 != null) {
				optionalToolId3 = optionalLookupTool3.getRequiredId();
			}
			else {
				optionalToolId3 = null;
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupTool3", "argObj", argObj, "GiKbJpaTool");
		}
	}

	@Override
	public void setOptionalLookupTool3(IGiKbProtTool argObj) {
		setOptionalLookupTool3(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool3(IGiKbPubTool argObj) {
		setOptionalLookupTool3(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool3(Short argToolId3) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool3", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingSchema.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool3", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId3);
		setOptionalLookupTool3(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool4() {
		return(optionalLookupTool4);
	}

	@Override
	public void setOptionalLookupTool4(IGiKbTool argObj) {
		if(argObj == null) {
			optionalLookupTool4 = null;
		}
		else if (argObj instanceof GiKbJpaTool) {
			optionalLookupTool4 = (GiKbJpaTool)argObj;
			if (optionalLookupTool4 != null) {
				optionalToolId4 = optionalLookupTool4.getRequiredId();
			}
			else {
				optionalToolId4 = null;
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupTool4", "argObj", argObj, "GiKbJpaTool");
		}
	}

	@Override
	public void setOptionalLookupTool4(IGiKbProtTool argObj) {
		setOptionalLookupTool4(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool4(IGiKbPubTool argObj) {
		setOptionalLookupTool4(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool4(Short argToolId4) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool4", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingSchema.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool4", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId4);
		setOptionalLookupTool4(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool5() {
		return(optionalLookupTool5);
	}

	@Override
	public void setOptionalLookupTool5(IGiKbTool argObj) {
		if(argObj == null) {
			optionalLookupTool5 = null;
		}
		else if (argObj instanceof GiKbJpaTool) {
			optionalLookupTool5 = (GiKbJpaTool)argObj;
			if (optionalLookupTool5 != null) {
				optionalToolId5 = optionalLookupTool5.getRequiredId();
			}
			else {
				optionalToolId5 = null;
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupTool5", "argObj", argObj, "GiKbJpaTool");
		}
	}

	@Override
	public void setOptionalLookupTool5(IGiKbProtTool argObj) {
		setOptionalLookupTool5(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool5(IGiKbPubTool argObj) {
		setOptionalLookupTool5(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool5(Short argToolId5) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool5", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingSchema.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool5", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId5);
		setOptionalLookupTool5(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool6() {
		return(optionalLookupTool6);
	}

	@Override
	public void setOptionalLookupTool6(IGiKbTool argObj) {
		if(argObj == null) {
			optionalLookupTool6 = null;
		}
		else if (argObj instanceof GiKbJpaTool) {
			optionalLookupTool6 = (GiKbJpaTool)argObj;
			if (optionalLookupTool6 != null) {
				optionalToolId6 = optionalLookupTool6.getRequiredId();
			}
			else {
				optionalToolId6 = null;
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupTool6", "argObj", argObj, "GiKbJpaTool");
		}
	}

	@Override
	public void setOptionalLookupTool6(IGiKbProtTool argObj) {
		setOptionalLookupTool6(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool6(IGiKbPubTool argObj) {
		setOptionalLookupTool6(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool6(Short argToolId6) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool6", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingSchema.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool6", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId6);
		setOptionalLookupTool6(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool7() {
		return(optionalLookupTool7);
	}

	@Override
	public void setOptionalLookupTool7(IGiKbTool argObj) {
		if(argObj == null) {
			optionalLookupTool7 = null;
		}
		else if (argObj instanceof GiKbJpaTool) {
			optionalLookupTool7 = (GiKbJpaTool)argObj;
			if (optionalLookupTool7 != null) {
				optionalToolId7 = optionalLookupTool7.getRequiredId();
			}
			else {
				optionalToolId7 = null;
			}
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setLookupTool7", "argObj", argObj, "GiKbJpaTool");
		}
	}

	@Override
	public void setOptionalLookupTool7(IGiKbProtTool argObj) {
		setOptionalLookupTool7(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool7(IGiKbPubTool argObj) {
		setOptionalLookupTool7(argObj.getRequiredId());
	}

	@Override
	public void setOptionalLookupTool7(Short argToolId7) {
		IGiKbSchema targetBackingSchema = IGiKbSchema.getBackingGiKb();
		if (targetBackingSchema == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool7", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingSchema.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool7", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId7);
		setOptionalLookupTool7(targetRec);
	}

	@Override
	public $implCommaIJavaOptAtomType$ getPKey() {
		return getRequiredId();
	}

	@Override
	public void setPKey($implCommaIJavaOptAtomType$ requiredId) {
		this.requiredId = requiredId;
	}

	@Override
	public short getRequiredId() {
		return(getPKey().getRequiredId());
	}

	@Override
	public void setRequiredId( short value ) {
		if( value < IGiKbPubToolSet.ID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredId",
				1,
				"value",
				value,
				IGiKbPubToolSet.ID_MIN_VALUE );
		}
		if( value > IGiKbPubToolSet.ID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredId",
				1,
				"value",
				value,
				IGiKbPubToolSet.ID_MAX_VALUE );
		}
		getPKey().setRequiredId(value);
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
		else if( value.length() > 511 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredName",
				1,
				"value.length()",
				value.length(),
				511 );
		}
		requiredName = value;
	}

	@Override
	public String getOptionalDescr() {
		return(optionalDescr);
	}

	public void setOptionalDescr( String value ) {
		if( value != null && value.length() > 255 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalDescr",
				1,
				"value.length()",
				value.length(),
				255 );
		}
		optionalDescr = value;
	}

	@Override
	public String getOptionalRevisionString() {
		return(optionalRevisionString);
	}

	public void setOptionalRevisionString( String value ) {
		if( value != null && value.length() > 255 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalRevisionString",
				1,
				"value.length()",
				value.length(),
				255 );
		}
		optionalRevisionString = value;
	}

	@Override
	public boolean getRequiredIsSupported() {
		return(requiredIsSupported);
	}

	public void setRequiredIsSupported( boolean value ) {
		requiredIsSupported = value;
	}

	@Override
	public boolean getRequiredGenerate() {
		return(requiredGenerate);
	}

	public void setRequiredGenerate( boolean value ) {
		requiredGenerate = value;
	}

	@Override
	public short getRequiredToolId0() {
		return(requiredToolId0);
	}

	@Override
	public void setRequiredToolId0( short value ) {
		if( value < IGiKbPubToolSet.TOOLID0_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredToolId0",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID0_MIN_VALUE );
		}
		if( value > IGiKbPubToolSet.TOOLID0_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredToolId0",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID0_MAX_VALUE );
		}
		requiredToolId0 = value;
	}

	@Override
	public Short getOptionalToolId1() {
		return(optionalToolId1);
	}

	@Override
	public void setOptionalToolId1( Short value ) {
		if( value < IGiKbPubToolSet.TOOLID1_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalToolId1",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID1_MIN_VALUE );
		}
		if( value > IGiKbPubToolSet.TOOLID1_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalToolId1",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID1_MAX_VALUE );
		}
		optionalToolId1 = value;
	}

	@Override
	public Short getOptionalToolId2() {
		return(optionalToolId2);
	}

	@Override
	public void setOptionalToolId2( Short value ) {
		if( value < IGiKbPubToolSet.TOOLID2_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalToolId2",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID2_MIN_VALUE );
		}
		if( value > IGiKbPubToolSet.TOOLID2_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalToolId2",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID2_MAX_VALUE );
		}
		optionalToolId2 = value;
	}

	@Override
	public Short getOptionalToolId3() {
		return(optionalToolId3);
	}

	@Override
	public void setOptionalToolId3( Short value ) {
		if( value < IGiKbPubToolSet.TOOLID3_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalToolId3",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID3_MIN_VALUE );
		}
		if( value > IGiKbPubToolSet.TOOLID3_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalToolId3",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID3_MAX_VALUE );
		}
		optionalToolId3 = value;
	}

	@Override
	public Short getOptionalToolId4() {
		return(optionalToolId4);
	}

	@Override
	public void setOptionalToolId4( Short value ) {
		if( value < IGiKbPubToolSet.TOOLID4_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalToolId4",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID4_MIN_VALUE );
		}
		if( value > IGiKbPubToolSet.TOOLID4_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalToolId4",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID4_MAX_VALUE );
		}
		optionalToolId4 = value;
	}

	@Override
	public Short getOptionalToolId5() {
		return(optionalToolId5);
	}

	@Override
	public void setOptionalToolId5( Short value ) {
		if( value < IGiKbPubToolSet.TOOLID5_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalToolId5",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID5_MIN_VALUE );
		}
		if( value > IGiKbPubToolSet.TOOLID5_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalToolId5",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID5_MAX_VALUE );
		}
		optionalToolId5 = value;
	}

	@Override
	public Short getOptionalToolId6() {
		return(optionalToolId6);
	}

	@Override
	public void setOptionalToolId6( Short value ) {
		if( value < IGiKbPubToolSet.TOOLID6_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalToolId6",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID6_MIN_VALUE );
		}
		if( value > IGiKbPubToolSet.TOOLID6_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalToolId6",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID6_MAX_VALUE );
		}
		optionalToolId6 = value;
	}

	@Override
	public Short getOptionalToolId7() {
		return(optionalToolId7);
	}

	@Override
	public void setOptionalToolId7( Short value ) {
		if( value < IGiKbPubToolSet.TOOLID7_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setOptionalToolId7",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID7_MIN_VALUE );
		}
		if( value > IGiKbPubToolSet.TOOLID7_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalToolId7",
				1,
				"value",
				value,
				IGiKbPubToolSet.TOOLID7_MAX_VALUE );
		}
		optionalToolId7 = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbToolSet) {
			IGiKbToolSet rhs = (IGiKbToolSet)obj;
			if( getRequiredId() != rhs.getRequiredId() ) {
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
			if( getOptionalDescr() != null ) {
				if( rhs.getOptionalDescr() != null ) {
					if( ! getOptionalDescr().equals( rhs.getOptionalDescr() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalDescr() != null ) {
					return( false );
				}
			}
			if( getOptionalRevisionString() != null ) {
				if( rhs.getOptionalRevisionString() != null ) {
					if( ! getOptionalRevisionString().equals( rhs.getOptionalRevisionString() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRevisionString() != null ) {
					return( false );
				}
			}
			if( getRequiredIsSupported() != rhs.getRequiredIsSupported() ) {
				return( false );
			}
			if( getRequiredGenerate() != rhs.getRequiredGenerate() ) {
				return( false );
			}
			if( getRequiredToolId0() != rhs.getRequiredToolId0() ) {
				return( false );
			}
			if( getOptionalToolId1() != null ) {
				if( rhs.getOptionalToolId1() != null ) {
					if( ! getOptionalToolId1().equals( rhs.getOptionalToolId1() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId1() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId2() != null ) {
				if( rhs.getOptionalToolId2() != null ) {
					if( ! getOptionalToolId2().equals( rhs.getOptionalToolId2() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId2() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId3() != null ) {
				if( rhs.getOptionalToolId3() != null ) {
					if( ! getOptionalToolId3().equals( rhs.getOptionalToolId3() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId3() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId4() != null ) {
				if( rhs.getOptionalToolId4() != null ) {
					if( ! getOptionalToolId4().equals( rhs.getOptionalToolId4() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId4() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId5() != null ) {
				if( rhs.getOptionalToolId5() != null ) {
					if( ! getOptionalToolId5().equals( rhs.getOptionalToolId5() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId5() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId6() != null ) {
				if( rhs.getOptionalToolId6() != null ) {
					if( ! getOptionalToolId6().equals( rhs.getOptionalToolId6() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId6() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId7() != null ) {
				if( rhs.getOptionalToolId7() != null ) {
					if( ! getOptionalToolId7().equals( rhs.getOptionalToolId7() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSetH) {
			IGiKbToolSetH rhs = (IGiKbToolSetH)obj;
			if( getRequiredId() != rhs.getRequiredId() ) {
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
			if( getOptionalDescr() != null ) {
				if( rhs.getOptionalDescr() != null ) {
					if( ! getOptionalDescr().equals( rhs.getOptionalDescr() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalDescr() != null ) {
					return( false );
				}
			}
			if( getOptionalRevisionString() != null ) {
				if( rhs.getOptionalRevisionString() != null ) {
					if( ! getOptionalRevisionString().equals( rhs.getOptionalRevisionString() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalRevisionString() != null ) {
					return( false );
				}
			}
			if( getRequiredIsSupported() != rhs.getRequiredIsSupported() ) {
				return( false );
			}
			if( getRequiredGenerate() != rhs.getRequiredGenerate() ) {
				return( false );
			}
			if( getRequiredToolId0() != rhs.getRequiredToolId0() ) {
				return( false );
			}
			if( getOptionalToolId1() != null ) {
				if( rhs.getOptionalToolId1() != null ) {
					if( ! getOptionalToolId1().equals( rhs.getOptionalToolId1() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId1() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId2() != null ) {
				if( rhs.getOptionalToolId2() != null ) {
					if( ! getOptionalToolId2().equals( rhs.getOptionalToolId2() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId2() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId3() != null ) {
				if( rhs.getOptionalToolId3() != null ) {
					if( ! getOptionalToolId3().equals( rhs.getOptionalToolId3() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId3() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId4() != null ) {
				if( rhs.getOptionalToolId4() != null ) {
					if( ! getOptionalToolId4().equals( rhs.getOptionalToolId4() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId4() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId5() != null ) {
				if( rhs.getOptionalToolId5() != null ) {
					if( ! getOptionalToolId5().equals( rhs.getOptionalToolId5() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId5() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId6() != null ) {
				if( rhs.getOptionalToolId6() != null ) {
					if( ! getOptionalToolId6().equals( rhs.getOptionalToolId6() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId6() != null ) {
					return( false );
				}
			}
			if( getOptionalToolId7() != null ) {
				if( rhs.getOptionalToolId7() != null ) {
					if( ! getOptionalToolId7().equals( rhs.getOptionalToolId7() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSetHPKey) {
			IGiKbToolSetHPKey rhs = (IGiKbToolSetHPKey)obj;
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSetByNameIdxKey) {
			IGiKbToolSetByNameIdxKey rhs = (IGiKbToolSetByNameIdxKey)obj;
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
			return( true );
		}
		else if (obj instanceof IGiKbToolSetByTool0IdxKey) {
			IGiKbToolSetByTool0IdxKey rhs = (IGiKbToolSetByTool0IdxKey)obj;
			if( getRequiredToolId0() != rhs.getRequiredToolId0() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSetByTool1IdxKey) {
			IGiKbToolSetByTool1IdxKey rhs = (IGiKbToolSetByTool1IdxKey)obj;
			if( getOptionalToolId1() != null ) {
				if( rhs.getOptionalToolId1() != null ) {
					if( ! getOptionalToolId1().equals( rhs.getOptionalToolId1() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId1() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSetByTool2IdxKey) {
			IGiKbToolSetByTool2IdxKey rhs = (IGiKbToolSetByTool2IdxKey)obj;
			if( getOptionalToolId2() != null ) {
				if( rhs.getOptionalToolId2() != null ) {
					if( ! getOptionalToolId2().equals( rhs.getOptionalToolId2() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId2() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSetByTool3IdxKey) {
			IGiKbToolSetByTool3IdxKey rhs = (IGiKbToolSetByTool3IdxKey)obj;
			if( getOptionalToolId3() != null ) {
				if( rhs.getOptionalToolId3() != null ) {
					if( ! getOptionalToolId3().equals( rhs.getOptionalToolId3() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId3() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSetByTool4IdxKey) {
			IGiKbToolSetByTool4IdxKey rhs = (IGiKbToolSetByTool4IdxKey)obj;
			if( getOptionalToolId4() != null ) {
				if( rhs.getOptionalToolId4() != null ) {
					if( ! getOptionalToolId4().equals( rhs.getOptionalToolId4() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId4() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSetByTool5IdxKey) {
			IGiKbToolSetByTool5IdxKey rhs = (IGiKbToolSetByTool5IdxKey)obj;
			if( getOptionalToolId5() != null ) {
				if( rhs.getOptionalToolId5() != null ) {
					if( ! getOptionalToolId5().equals( rhs.getOptionalToolId5() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId5() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSetByTool6IdxKey) {
			IGiKbToolSetByTool6IdxKey rhs = (IGiKbToolSetByTool6IdxKey)obj;
			if( getOptionalToolId6() != null ) {
				if( rhs.getOptionalToolId6() != null ) {
					if( ! getOptionalToolId6().equals( rhs.getOptionalToolId6() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId6() != null ) {
					return( false );
				}
			}
			return( true );
		}
		else if (obj instanceof IGiKbToolSetByTool7IdxKey) {
			IGiKbToolSetByTool7IdxKey rhs = (IGiKbToolSetByTool7IdxKey)obj;
			if( getOptionalToolId7() != null ) {
				if( rhs.getOptionalToolId7() != null ) {
					if( ! getOptionalToolId7().equals( rhs.getOptionalToolId7() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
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
		int hashCode = getPKey().hashCode();
		hashCode = ( hashCode * 0x10000 ) + getRequiredId();
		if( getRequiredName() != null ) {
			hashCode = hashCode + getRequiredName().hashCode();
		}
		if( getOptionalDescr() != null ) {
			hashCode = hashCode + getOptionalDescr().hashCode();
		}
		if( getOptionalRevisionString() != null ) {
			hashCode = hashCode + getOptionalRevisionString().hashCode();
		}
		if( getRequiredIsSupported() ) {
			hashCode = ( hashCode * 2 ) + 1;
		}
		else {
			hashCode = hashCode * 2;
		}
		if( getRequiredGenerate() ) {
			hashCode = ( hashCode * 2 ) + 1;
		}
		else {
			hashCode = hashCode * 2;
		}
		hashCode = ( hashCode * 0x10000 ) + getRequiredToolId0();
		if( getOptionalToolId1() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalToolId1();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		if( getOptionalToolId2() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalToolId2();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		if( getOptionalToolId3() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalToolId3();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		if( getOptionalToolId4() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalToolId4();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		if( getOptionalToolId5() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalToolId5();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		if( getOptionalToolId6() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalToolId6();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		if( getOptionalToolId7() != null ) {
			hashCode = ( hashCode * 0x10000 ) + getOptionalToolId7();
		}
		else {
			hashCode = (hashCode * 0x10000 );
		}
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbToolSet) {
			IGiKbToolSet rhs = (IGiKbToolSet)obj;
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
			if( getOptionalDescr() != null ) {
				if( rhs.getOptionalDescr() != null ) {
					cmp = getOptionalDescr().compareTo( rhs.getOptionalDescr() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalDescr() != null ) {
					return( -1 );
				}
			}
			if( getOptionalRevisionString() != null ) {
				if( rhs.getOptionalRevisionString() != null ) {
					cmp = getOptionalRevisionString().compareTo( rhs.getOptionalRevisionString() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRevisionString() != null ) {
					return( -1 );
				}
			}
			if( getRequiredIsSupported() ) {
				if( ! rhs.getRequiredIsSupported() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsSupported() ) {
					return( -1 );
				}
			}
			if( getRequiredGenerate() ) {
				if( ! rhs.getRequiredGenerate() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredGenerate() ) {
					return( -1 );
				}
			}
			if( getRequiredToolId0() < rhs.getRequiredToolId0() ) {
				return( -1 );
			}
			else if( getRequiredToolId0() > rhs.getRequiredToolId0() ) {
				return( 1 );
			}
			if( getOptionalToolId1() != null ) {
				Short lhsToolId1 = getOptionalToolId1();
				if( rhs.getOptionalToolId1() != null ) {
					Short rhsToolId1 = rhs.getOptionalToolId1();
					cmp = lhsToolId1.compareTo( rhsToolId1 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId1() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId2() != null ) {
				Short lhsToolId2 = getOptionalToolId2();
				if( rhs.getOptionalToolId2() != null ) {
					Short rhsToolId2 = rhs.getOptionalToolId2();
					cmp = lhsToolId2.compareTo( rhsToolId2 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId2() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId3() != null ) {
				Short lhsToolId3 = getOptionalToolId3();
				if( rhs.getOptionalToolId3() != null ) {
					Short rhsToolId3 = rhs.getOptionalToolId3();
					cmp = lhsToolId3.compareTo( rhsToolId3 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId3() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId4() != null ) {
				Short lhsToolId4 = getOptionalToolId4();
				if( rhs.getOptionalToolId4() != null ) {
					Short rhsToolId4 = rhs.getOptionalToolId4();
					cmp = lhsToolId4.compareTo( rhsToolId4 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId4() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId5() != null ) {
				Short lhsToolId5 = getOptionalToolId5();
				if( rhs.getOptionalToolId5() != null ) {
					Short rhsToolId5 = rhs.getOptionalToolId5();
					cmp = lhsToolId5.compareTo( rhsToolId5 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId5() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId6() != null ) {
				Short lhsToolId6 = getOptionalToolId6();
				if( rhs.getOptionalToolId6() != null ) {
					Short rhsToolId6 = rhs.getOptionalToolId6();
					cmp = lhsToolId6.compareTo( rhsToolId6 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId6() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId7() != null ) {
				Short lhsToolId7 = getOptionalToolId7();
				if( rhs.getOptionalToolId7() != null ) {
					Short rhsToolId7 = rhs.getOptionalToolId7();
					cmp = lhsToolId7.compareTo( rhsToolId7 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSetHPKey) {
			IGiKbToolSetHPKey rhs = (IGiKbToolSetHPKey)obj;
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbToolSetH ) {
			IGiKbToolSetH rhs = (IGiKbToolSetH)obj;
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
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
			if( getOptionalDescr() != null ) {
				if( rhs.getOptionalDescr() != null ) {
					cmp = getOptionalDescr().compareTo( rhs.getOptionalDescr() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalDescr() != null ) {
					return( -1 );
				}
			}
			if( getOptionalRevisionString() != null ) {
				if( rhs.getOptionalRevisionString() != null ) {
					cmp = getOptionalRevisionString().compareTo( rhs.getOptionalRevisionString() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalRevisionString() != null ) {
					return( -1 );
				}
			}
			if( getRequiredIsSupported() ) {
				if( ! rhs.getRequiredIsSupported() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredIsSupported() ) {
					return( -1 );
				}
			}
			if( getRequiredGenerate() ) {
				if( ! rhs.getRequiredGenerate() ) {
					return( 1 );
				}
			}
			else {
				if( rhs.getRequiredGenerate() ) {
					return( -1 );
				}
			}
			if( getRequiredToolId0() < rhs.getRequiredToolId0() ) {
				return( -1 );
			}
			else if( getRequiredToolId0() > rhs.getRequiredToolId0() ) {
				return( 1 );
			}
			if( getOptionalToolId1() != null ) {
				Short lhsToolId1 = getOptionalToolId1();
				if( rhs.getOptionalToolId1() != null ) {
					Short rhsToolId1 = rhs.getOptionalToolId1();
					cmp = lhsToolId1.compareTo( rhsToolId1 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId1() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId2() != null ) {
				Short lhsToolId2 = getOptionalToolId2();
				if( rhs.getOptionalToolId2() != null ) {
					Short rhsToolId2 = rhs.getOptionalToolId2();
					cmp = lhsToolId2.compareTo( rhsToolId2 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId2() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId3() != null ) {
				Short lhsToolId3 = getOptionalToolId3();
				if( rhs.getOptionalToolId3() != null ) {
					Short rhsToolId3 = rhs.getOptionalToolId3();
					cmp = lhsToolId3.compareTo( rhsToolId3 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId3() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId4() != null ) {
				Short lhsToolId4 = getOptionalToolId4();
				if( rhs.getOptionalToolId4() != null ) {
					Short rhsToolId4 = rhs.getOptionalToolId4();
					cmp = lhsToolId4.compareTo( rhsToolId4 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId4() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId5() != null ) {
				Short lhsToolId5 = getOptionalToolId5();
				if( rhs.getOptionalToolId5() != null ) {
					Short rhsToolId5 = rhs.getOptionalToolId5();
					cmp = lhsToolId5.compareTo( rhsToolId5 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId5() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId6() != null ) {
				Short lhsToolId6 = getOptionalToolId6();
				if( rhs.getOptionalToolId6() != null ) {
					Short rhsToolId6 = rhs.getOptionalToolId6();
					cmp = lhsToolId6.compareTo( rhsToolId6 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId6() != null ) {
					return( -1 );
				}
			}
			if( getOptionalToolId7() != null ) {
				Short lhsToolId7 = getOptionalToolId7();
				if( rhs.getOptionalToolId7() != null ) {
					Short rhsToolId7 = rhs.getOptionalToolId7();
					cmp = lhsToolId7.compareTo( rhsToolId7 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSetByNameIdxKey) {
			IGiKbToolSetByNameIdxKey rhs = (IGiKbToolSetByNameIdxKey)obj;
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
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSetByTool0IdxKey) {
			IGiKbToolSetByTool0IdxKey rhs = (IGiKbToolSetByTool0IdxKey)obj;
			if( getRequiredToolId0() < rhs.getRequiredToolId0() ) {
				return( -1 );
			}
			else if( getRequiredToolId0() > rhs.getRequiredToolId0() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSetByTool1IdxKey) {
			IGiKbToolSetByTool1IdxKey rhs = (IGiKbToolSetByTool1IdxKey)obj;
			if( getOptionalToolId1() != null ) {
				Short lhsToolId1 = getOptionalToolId1();
				if( rhs.getOptionalToolId1() != null ) {
					Short rhsToolId1 = rhs.getOptionalToolId1();
					cmp = lhsToolId1.compareTo( rhsToolId1 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId1() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSetByTool2IdxKey) {
			IGiKbToolSetByTool2IdxKey rhs = (IGiKbToolSetByTool2IdxKey)obj;
			if( getOptionalToolId2() != null ) {
				Short lhsToolId2 = getOptionalToolId2();
				if( rhs.getOptionalToolId2() != null ) {
					Short rhsToolId2 = rhs.getOptionalToolId2();
					cmp = lhsToolId2.compareTo( rhsToolId2 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId2() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSetByTool3IdxKey) {
			IGiKbToolSetByTool3IdxKey rhs = (IGiKbToolSetByTool3IdxKey)obj;
			if( getOptionalToolId3() != null ) {
				Short lhsToolId3 = getOptionalToolId3();
				if( rhs.getOptionalToolId3() != null ) {
					Short rhsToolId3 = rhs.getOptionalToolId3();
					cmp = lhsToolId3.compareTo( rhsToolId3 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId3() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSetByTool4IdxKey) {
			IGiKbToolSetByTool4IdxKey rhs = (IGiKbToolSetByTool4IdxKey)obj;
			if( getOptionalToolId4() != null ) {
				Short lhsToolId4 = getOptionalToolId4();
				if( rhs.getOptionalToolId4() != null ) {
					Short rhsToolId4 = rhs.getOptionalToolId4();
					cmp = lhsToolId4.compareTo( rhsToolId4 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId4() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSetByTool5IdxKey) {
			IGiKbToolSetByTool5IdxKey rhs = (IGiKbToolSetByTool5IdxKey)obj;
			if( getOptionalToolId5() != null ) {
				Short lhsToolId5 = getOptionalToolId5();
				if( rhs.getOptionalToolId5() != null ) {
					Short rhsToolId5 = rhs.getOptionalToolId5();
					cmp = lhsToolId5.compareTo( rhsToolId5 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId5() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSetByTool6IdxKey) {
			IGiKbToolSetByTool6IdxKey rhs = (IGiKbToolSetByTool6IdxKey)obj;
			if( getOptionalToolId6() != null ) {
				Short lhsToolId6 = getOptionalToolId6();
				if( rhs.getOptionalToolId6() != null ) {
					Short rhsToolId6 = rhs.getOptionalToolId6();
					cmp = lhsToolId6.compareTo( rhsToolId6 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId6() != null ) {
					return( -1 );
				}
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbToolSetByTool7IdxKey) {
			IGiKbToolSetByTool7IdxKey rhs = (IGiKbToolSetByTool7IdxKey)obj;
			if( getOptionalToolId7() != null ) {
				Short lhsToolId7 = getOptionalToolId7();
				if( rhs.getOptionalToolId7() != null ) {
					Short rhsToolId7 = rhs.getOptionalToolId7();
					cmp = lhsToolId7.compareTo( rhsToolId7 );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalToolId7() != null ) {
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
	public void set( IGiKbToolSet src ) {
		setToolSet( src );
	}

	@Override
	public void setToolSet( IGiKbToolSet src ) {
		setRequiredId(src.getRequiredId());
		setRequiredRevision( src.getRequiredRevision() );
		setRequiredLookupTool0(src.getRequiredLookupTool0());
		setOptionalLookupTool1(src.getOptionalLookupTool1());
		setOptionalLookupTool2(src.getOptionalLookupTool2());
		setOptionalLookupTool3(src.getOptionalLookupTool3());
		setOptionalLookupTool4(src.getOptionalLookupTool4());
		setOptionalLookupTool5(src.getOptionalLookupTool5());
		setOptionalLookupTool6(src.getOptionalLookupTool6());
		setOptionalLookupTool7(src.getOptionalLookupTool7());
		setRequiredName(src.getRequiredName());
		setOptionalDescr(src.getOptionalDescr());
		setOptionalRevisionString(src.getOptionalRevisionString());
		setRequiredIsSupported(src.getRequiredIsSupported());
		setRequiredGenerate(src.getRequiredGenerate());
		setRequiredToolId0(src.getRequiredToolId0());
		setOptionalToolId1(src.getOptionalToolId1());
		setOptionalToolId2(src.getOptionalToolId2());
		setOptionalToolId3(src.getOptionalToolId3());
		setOptionalToolId4(src.getOptionalToolId4());
		setOptionalToolId5(src.getOptionalToolId5());
		setOptionalToolId6(src.getOptionalToolId6());
		setOptionalToolId7(src.getOptionalToolId7());
	}

	@Override
	public void set( IGiKbToolSetH src ) {
		setToolSet( src );
	}

	@Override
	public void setToolSet( IGiKbToolSetH src ) {
		setRequiredId(src.getRequiredId());
		setRequiredLookupTool0(src.getRequiredToolId0());
		setOptionalLookupTool1(src.getOptionalToolId1());
		setOptionalLookupTool2(src.getOptionalToolId2());
		setOptionalLookupTool3(src.getOptionalToolId3());
		setOptionalLookupTool4(src.getOptionalToolId4());
		setOptionalLookupTool5(src.getOptionalToolId5());
		setOptionalLookupTool6(src.getOptionalToolId6());
		setOptionalLookupTool7(src.getOptionalToolId7());
		setRequiredName(src.getRequiredName());
		setOptionalDescr(src.getOptionalDescr());
		setOptionalRevisionString(src.getOptionalRevisionString());
		setRequiredIsSupported(src.getRequiredIsSupported());
		setRequiredGenerate(src.getRequiredGenerate());
		setRequiredToolId0(src.getRequiredToolId0());
		setOptionalToolId1(src.getOptionalToolId1());
		setOptionalToolId2(src.getOptionalToolId2());
		setOptionalToolId3(src.getOptionalToolId3());
		setOptionalToolId4(src.getOptionalToolId4());
		setOptionalToolId5(src.getOptionalToolId5());
		setOptionalToolId6(src.getOptionalToolId6());
		setOptionalToolId7(src.getOptionalToolId7());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = ""
			+ " RequiredId=" + "\"" + Short.toString( getRequiredId() ) + "\""
			+ " classCode=\"" + getClassCode() + "\""
			+ " RequiredRevision=\"" + Integer.toString( getRequiredRevision() ) + "\""
			+ " RequiredId=" + "\"" + Short.toString( getRequiredId() ) + "\""
			+ " RequiredName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredName() ) + "\""
			+ " OptionalDescr=" + ( ( getOptionalDescr() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalDescr() ) + "\"" )
			+ " OptionalRevisionString=" + ( ( getOptionalRevisionString() == null ) ? "null" : "\"" + StringEscapeUtils.escapeXml11( getOptionalRevisionString() ) + "\"" )
			+ " RequiredIsSupported=" + (( getRequiredIsSupported() ) ? "\"true\"" : "\"false\"" )
			+ " RequiredGenerate=" + (( getRequiredGenerate() ) ? "\"true\"" : "\"false\"" )
			+ " RequiredToolId0=" + "\"" + Short.toString( getRequiredToolId0() ) + "\""
			+ " OptionalToolId1=" + ( ( getOptionalToolId1() == null ) ? "null" : "\"" + getOptionalToolId1().toString() + "\"" )
			+ " OptionalToolId2=" + ( ( getOptionalToolId2() == null ) ? "null" : "\"" + getOptionalToolId2().toString() + "\"" )
			+ " OptionalToolId3=" + ( ( getOptionalToolId3() == null ) ? "null" : "\"" + getOptionalToolId3().toString() + "\"" )
			+ " OptionalToolId4=" + ( ( getOptionalToolId4() == null ) ? "null" : "\"" + getOptionalToolId4().toString() + "\"" )
			+ " OptionalToolId5=" + ( ( getOptionalToolId5() == null ) ? "null" : "\"" + getOptionalToolId5().toString() + "\"" )
			+ " OptionalToolId6=" + ( ( getOptionalToolId6() == null ) ? "null" : "\"" + getOptionalToolId6().toString() + "\"" )
			+ " OptionalToolId7=" + ( ( getOptionalToolId7() == null ) ? "null" : "\"" + getOptionalToolId7().toString() + "\"" );
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaToolSet" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
