// Description: Java 25 JPA implementation of a GiKb schema.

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
//package server.markhome.giai.v1_1.gikb.gikb.jpa;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.net.InetAddress;
import java.util.*;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.concurrent.atomic.*;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.CFXmlUtil;

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikb.jpa.GiKbJpaHooksSchema;

import server.markhome.giai.v1_1.gikb.gikb.buff.GiKbBuffSchema;
import server.markhome.giai.v1_1.gikb.gikb.buff.GiKbBuffFactoryService;

public class GiKbJpaSchema
	implements IGiKbSchema
{
	private static GiKbJpaHooksSchema gikbJpaHooksSchema = null;

	protected static IGiKbTablePerms tablePerms;
	protected IGiKbClusterTable tableCluster;
	protected IGiKbDefClassTable tableDefClass;
	protected IGiKbGelBoilerplateTable tableGelBoilerplate;
	protected IGiKbGelBuiltinTable tableGelBuiltin;
	protected IGiKbGelCacheTable tableGelCache;
	protected IGiKbGelCallTable tableGelCall;
	protected IGiKbGelConstrainTable tableGelConstrain;
	protected IGiKbGelCounterTable tableGelCounter;
	protected IGiKbGelErrorTable tableGelError;
	protected IGiKbGelExecutableTable tableGelExecutable;
	protected IGiKbGelExpansionTable tableGelExpansion;
	protected IGiKbGelInstructionTable tableGelInstruction;
	protected IGiKbGelIteratorTable tableGelIterator;
	protected IGiKbGelModifierTable tableGelModifier;
	protected IGiKbGelPopTable tableGelPop;
	protected IGiKbGelPrefixLineTable tableGelPrefixLine;
	protected IGiKbGelReferenceTable tableGelReference;
	protected IGiKbGelSequenceTable tableGelSequence;
	protected IGiKbGelSpreadTable tableGelSpread;
	protected IGiKbGelSwitchTable tableGelSwitch;
	protected IGiKbGelSwitchLimbTable tableGelSwitchLimb;
	protected IGiKbGenBindTable tableGenBind;
	protected IGiKbGenFileTable tableGenFile;
	protected IGiKbGenItemTable tableGenItem;
	protected IGiKbGenIteratorTable tableGenIterator;
	protected IGiKbGenReferenceTable tableGenReference;
	protected IGiKbGenRuleTable tableGenRule;
	protected IGiKbGenTruncTable tableGenTrunc;
	protected IGiKbHostNodeTable tableHostNode;
	protected IGiKbRuleCartTable tableRuleCart;
	protected IGiKbRuleTypeTable tableRuleType;
	protected IGiKbSecAppTable tableSecApp;
	protected IGiKbSecDeviceTable tableSecDevice;
	protected IGiKbSecFormTable tableSecForm;
	protected IGiKbSecGroupTable tableSecGroup;
	protected IGiKbSecGroupFormTable tableSecGroupForm;
	protected IGiKbSecGrpIncTable tableSecGrpInc;
	protected IGiKbSecGrpMembTable tableSecGrpMemb;
	protected IGiKbSecSessionTable tableSecSession;
	protected IGiKbSecUserTable tableSecUser;
	protected IGiKbSysClusterTable tableSysCluster;
	protected IGiKbTSecGroupTable tableTSecGroup;
	protected IGiKbTSecGrpIncTable tableTSecGrpInc;
	protected IGiKbTSecGrpMembTable tableTSecGrpMemb;
	protected IGiKbTenantTable tableTenant;
	protected IGiKbToolTable tableTool;
	protected IGiKbToolSetTable tableToolSet;


	@Override
	public int initClassMapEntries(int value) {
		return( IGiKbSchema.doInitClassMapEntries(value) );
	}

	@Override
	public void wireRecConstructors() {
		IGiKbSchema.ClassMapEntry entry;
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbCluster.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbCluster ret = new GiKbJpaCluster();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbCluster.CLASS_CODE)[" + IGiKbCluster.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbHostNode.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbHostNode ret = new GiKbJpaHostNode();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbHostNode.CLASS_CODE)[" + IGiKbHostNode.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecApp.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecApp ret = new GiKbJpaSecApp();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecApp.CLASS_CODE)[" + IGiKbSecApp.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecDevice.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecDevice ret = new GiKbJpaSecDevice();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecDevice.CLASS_CODE)[" + IGiKbSecDevice.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecForm.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecForm ret = new GiKbJpaSecForm();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecForm.CLASS_CODE)[" + IGiKbSecForm.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGroup.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecGroup ret = new GiKbJpaSecGroup();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGroup.CLASS_CODE)[" + IGiKbSecGroup.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGroupForm.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecGroupForm ret = new GiKbJpaSecGroupForm();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGroupForm.CLASS_CODE)[" + IGiKbSecGroupForm.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGrpInc.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecGrpInc ret = new GiKbJpaSecGrpInc();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGrpInc.CLASS_CODE)[" + IGiKbSecGrpInc.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGrpMemb.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecGrpMemb ret = new GiKbJpaSecGrpMemb();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGrpMemb.CLASS_CODE)[" + IGiKbSecGrpMemb.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecSession.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecSession ret = new GiKbJpaSecSession();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecSession.CLASS_CODE)[" + IGiKbSecSession.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecUser.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecUser ret = new GiKbJpaSecUser();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecUser.CLASS_CODE)[" + IGiKbSecUser.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSysCluster.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSysCluster ret = new GiKbJpaSysCluster();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSysCluster.CLASS_CODE)[" + IGiKbSysCluster.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbTenant.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbTenant ret = new GiKbJpaTenant();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbTenant.CLASS_CODE)[" + IGiKbTenant.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGroup.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbTSecGroup ret = new GiKbJpaTSecGroup();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGroup.CLASS_CODE)[" + IGiKbTSecGroup.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGrpInc.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbTSecGrpInc ret = new GiKbJpaTSecGrpInc();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGrpInc.CLASS_CODE)[" + IGiKbTSecGrpInc.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGrpMemb.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbTSecGrpMemb ret = new GiKbJpaTSecGrpMemb();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGrpMemb.CLASS_CODE)[" + IGiKbTSecGrpMemb.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbDefClass.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbDefClass ret = new GiKbJpaDefClass();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbDefClass.CLASS_CODE)[" + IGiKbDefClass.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCache.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelCache ret = new GiKbJpaGelCache();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCache.CLASS_CODE)[" + IGiKbGelCache.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelInstruction.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelInstruction ret = new GiKbJpaGelInstruction();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelInstruction.CLASS_CODE)[" + IGiKbGelInstruction.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelIterator.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelIterator ret = new GiKbJpaGelIterator();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelIterator.CLASS_CODE)[" + IGiKbGelIterator.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSpread.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelSpread ret = new GiKbJpaGelSpread();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSpread.CLASS_CODE)[" + IGiKbGelSpread.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelPop.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelPop ret = new GiKbJpaGelPop();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelPop.CLASS_CODE)[" + IGiKbGelPop.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelPrefixLine.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelPrefixLine ret = new GiKbJpaGelPrefixLine();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelPrefixLine.CLASS_CODE)[" + IGiKbGelPrefixLine.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelReference.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelReference ret = new GiKbJpaGelReference();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelReference.CLASS_CODE)[" + IGiKbGelReference.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCall.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelCall ret = new GiKbJpaGelCall();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCall.CLASS_CODE)[" + IGiKbGelCall.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSequence.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelSequence ret = new GiKbJpaGelSequence();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSequence.CLASS_CODE)[" + IGiKbGelSequence.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSwitch.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelSwitch ret = new GiKbJpaGelSwitch();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSwitch.CLASS_CODE)[" + IGiKbGelSwitch.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSwitchLimb.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelSwitchLimb ret = new GiKbJpaGelSwitchLimb();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSwitchLimb.CLASS_CODE)[" + IGiKbGelSwitchLimb.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenItem.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenItem ret = new GiKbJpaGenItem();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenItem.CLASS_CODE)[" + IGiKbGenItem.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenIterator.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenIterator ret = new GiKbJpaGenIterator();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenIterator.CLASS_CODE)[" + IGiKbGenIterator.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenReference.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenReference ret = new GiKbJpaGenReference();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenReference.CLASS_CODE)[" + IGiKbGenReference.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenRule.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenRule ret = new GiKbJpaGenRule();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenRule.CLASS_CODE)[" + IGiKbGenRule.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenTrunc.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenTrunc ret = new GiKbJpaGenTrunc();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenTrunc.CLASS_CODE)[" + IGiKbGenTrunc.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbRuleCart.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbRuleCart ret = new GiKbJpaRuleCart();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbRuleCart.CLASS_CODE)[" + IGiKbRuleCart.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbRuleType.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbRuleType ret = new GiKbJpaRuleType();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbRuleType.CLASS_CODE)[" + IGiKbRuleType.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbTool.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbTool ret = new GiKbJpaTool();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbTool.CLASS_CODE)[" + IGiKbTool.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbToolSet.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbToolSet ret = new GiKbJpaToolSet();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbToolSet.CLASS_CODE)[" + IGiKbToolSet.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelBoilerplate.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelBoilerplate ret = new GiKbJpaGelBoilerplate();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelBoilerplate.CLASS_CODE)[" + IGiKbGelBoilerplate.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelError.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelError ret = new GiKbJpaGelError();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelError.CLASS_CODE)[" + IGiKbGelError.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelBuiltin.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelBuiltin ret = new GiKbJpaGelBuiltin();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelBuiltin.CLASS_CODE)[" + IGiKbGelBuiltin.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelConstrain.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelConstrain ret = new GiKbJpaGelConstrain();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelConstrain.CLASS_CODE)[" + IGiKbGelConstrain.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCounter.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelCounter ret = new GiKbJpaGelCounter();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCounter.CLASS_CODE)[" + IGiKbGelCounter.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelExecutable.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelExecutable ret = new GiKbJpaGelExecutable();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelExecutable.CLASS_CODE)[" + IGiKbGelExecutable.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelExpansion.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelExpansion ret = new GiKbJpaGelExpansion();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelExpansion.CLASS_CODE)[" + IGiKbGelExpansion.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelModifier.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelModifier ret = new GiKbJpaGelModifier();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelModifier.CLASS_CODE)[" + IGiKbGelModifier.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenBind.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenBind ret = new GiKbJpaGenBind();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenBind.CLASS_CODE)[" + IGiKbGenBind.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenFile.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenFile ret = new GiKbJpaGenFile();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbJpaSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenFile.CLASS_CODE)[" + IGiKbGenFile.CLASS_CODE + "]");
		}
	
	}

	@Override
	public void wireTableTableInstances() {
		if (tableCluster == null || !(tableCluster instanceof GiKbJpaClusterTable)) {
			tableCluster = new GiKbJpaClusterTable(this);
		}
		if (tableHostNode == null || !(tableHostNode instanceof GiKbJpaHostNodeTable)) {
			tableHostNode = new GiKbJpaHostNodeTable(this);
		}
		if (tableSecApp == null || !(tableSecApp instanceof GiKbJpaSecAppTable)) {
			tableSecApp = new GiKbJpaSecAppTable(this);
		}
		if (tableSecDevice == null || !(tableSecDevice instanceof GiKbJpaSecDeviceTable)) {
			tableSecDevice = new GiKbJpaSecDeviceTable(this);
		}
		if (tableSecForm == null || !(tableSecForm instanceof GiKbJpaSecFormTable)) {
			tableSecForm = new GiKbJpaSecFormTable(this);
		}
		if (tableSecGroup == null || !(tableSecGroup instanceof GiKbJpaSecGroupTable)) {
			tableSecGroup = new GiKbJpaSecGroupTable(this);
		}
		if (tableSecGroupForm == null || !(tableSecGroupForm instanceof GiKbJpaSecGroupFormTable)) {
			tableSecGroupForm = new GiKbJpaSecGroupFormTable(this);
		}
		if (tableSecGrpInc == null || !(tableSecGrpInc instanceof GiKbJpaSecGrpIncTable)) {
			tableSecGrpInc = new GiKbJpaSecGrpIncTable(this);
		}
		if (tableSecGrpMemb == null || !(tableSecGrpMemb instanceof GiKbJpaSecGrpMembTable)) {
			tableSecGrpMemb = new GiKbJpaSecGrpMembTable(this);
		}
		if (tableSecSession == null || !(tableSecSession instanceof GiKbJpaSecSessionTable)) {
			tableSecSession = new GiKbJpaSecSessionTable(this);
		}
		if (tableSecUser == null || !(tableSecUser instanceof GiKbJpaSecUserTable)) {
			tableSecUser = new GiKbJpaSecUserTable(this);
		}
		if (tableSysCluster == null || !(tableSysCluster instanceof GiKbJpaSysClusterTable)) {
			tableSysCluster = new GiKbJpaSysClusterTable(this);
		}
		if (tableTenant == null || !(tableTenant instanceof GiKbJpaTenantTable)) {
			tableTenant = new GiKbJpaTenantTable(this);
		}
		if (tableTSecGroup == null || !(tableTSecGroup instanceof GiKbJpaTSecGroupTable)) {
			tableTSecGroup = new GiKbJpaTSecGroupTable(this);
		}
		if (tableTSecGrpInc == null || !(tableTSecGrpInc instanceof GiKbJpaTSecGrpIncTable)) {
			tableTSecGrpInc = new GiKbJpaTSecGrpIncTable(this);
		}
		if (tableTSecGrpMemb == null || !(tableTSecGrpMemb instanceof GiKbJpaTSecGrpMembTable)) {
			tableTSecGrpMemb = new GiKbJpaTSecGrpMembTable(this);
		}
		if (tableDefClass == null || !(tableDefClass instanceof GiKbJpaDefClassTable)) {
			tableDefClass = new GiKbJpaDefClassTable(this);
		}
		if (tableGelCache == null || !(tableGelCache instanceof GiKbJpaGelCacheTable)) {
			tableGelCache = new GiKbJpaGelCacheTable(this);
		}
		if (tableGelInstruction == null || !(tableGelInstruction instanceof GiKbJpaGelInstructionTable)) {
			tableGelInstruction = new GiKbJpaGelInstructionTable(this);
		}
		if (tableGelIterator == null || !(tableGelIterator instanceof GiKbJpaGelIteratorTable)) {
			tableGelIterator = new GiKbJpaGelIteratorTable(this);
		}
		if (tableGelSpread == null || !(tableGelSpread instanceof GiKbJpaGelSpreadTable)) {
			tableGelSpread = new GiKbJpaGelSpreadTable(this);
		}
		if (tableGelPop == null || !(tableGelPop instanceof GiKbJpaGelPopTable)) {
			tableGelPop = new GiKbJpaGelPopTable(this);
		}
		if (tableGelPrefixLine == null || !(tableGelPrefixLine instanceof GiKbJpaGelPrefixLineTable)) {
			tableGelPrefixLine = new GiKbJpaGelPrefixLineTable(this);
		}
		if (tableGelReference == null || !(tableGelReference instanceof GiKbJpaGelReferenceTable)) {
			tableGelReference = new GiKbJpaGelReferenceTable(this);
		}
		if (tableGelCall == null || !(tableGelCall instanceof GiKbJpaGelCallTable)) {
			tableGelCall = new GiKbJpaGelCallTable(this);
		}
		if (tableGelSequence == null || !(tableGelSequence instanceof GiKbJpaGelSequenceTable)) {
			tableGelSequence = new GiKbJpaGelSequenceTable(this);
		}
		if (tableGelSwitch == null || !(tableGelSwitch instanceof GiKbJpaGelSwitchTable)) {
			tableGelSwitch = new GiKbJpaGelSwitchTable(this);
		}
		if (tableGelSwitchLimb == null || !(tableGelSwitchLimb instanceof GiKbJpaGelSwitchLimbTable)) {
			tableGelSwitchLimb = new GiKbJpaGelSwitchLimbTable(this);
		}
		if (tableGenItem == null || !(tableGenItem instanceof GiKbJpaGenItemTable)) {
			tableGenItem = new GiKbJpaGenItemTable(this);
		}
		if (tableGenIterator == null || !(tableGenIterator instanceof GiKbJpaGenIteratorTable)) {
			tableGenIterator = new GiKbJpaGenIteratorTable(this);
		}
		if (tableGenReference == null || !(tableGenReference instanceof GiKbJpaGenReferenceTable)) {
			tableGenReference = new GiKbJpaGenReferenceTable(this);
		}
		if (tableGenRule == null || !(tableGenRule instanceof GiKbJpaGenRuleTable)) {
			tableGenRule = new GiKbJpaGenRuleTable(this);
		}
		if (tableGenTrunc == null || !(tableGenTrunc instanceof GiKbJpaGenTruncTable)) {
			tableGenTrunc = new GiKbJpaGenTruncTable(this);
		}
		if (tableRuleCart == null || !(tableRuleCart instanceof GiKbJpaRuleCartTable)) {
			tableRuleCart = new GiKbJpaRuleCartTable(this);
		}
		if (tableRuleType == null || !(tableRuleType instanceof GiKbJpaRuleTypeTable)) {
			tableRuleType = new GiKbJpaRuleTypeTable(this);
		}
		if (tableTool == null || !(tableTool instanceof GiKbJpaToolTable)) {
			tableTool = new GiKbJpaToolTable(this);
		}
		if (tableToolSet == null || !(tableToolSet instanceof GiKbJpaToolSetTable)) {
			tableToolSet = new GiKbJpaToolSetTable(this);
		}
		if (tableGelBoilerplate == null || !(tableGelBoilerplate instanceof GiKbJpaGelBoilerplateTable)) {
			tableGelBoilerplate = new GiKbJpaGelBoilerplateTable(this);
		}
		if (tableGelError == null || !(tableGelError instanceof GiKbJpaGelErrorTable)) {
			tableGelError = new GiKbJpaGelErrorTable(this);
		}
		if (tableGelBuiltin == null || !(tableGelBuiltin instanceof GiKbJpaGelBuiltinTable)) {
			tableGelBuiltin = new GiKbJpaGelBuiltinTable(this);
		}
		if (tableGelConstrain == null || !(tableGelConstrain instanceof GiKbJpaGelConstrainTable)) {
			tableGelConstrain = new GiKbJpaGelConstrainTable(this);
		}
		if (tableGelCounter == null || !(tableGelCounter instanceof GiKbJpaGelCounterTable)) {
			tableGelCounter = new GiKbJpaGelCounterTable(this);
		}
		if (tableGelExecutable == null || !(tableGelExecutable instanceof GiKbJpaGelExecutableTable)) {
			tableGelExecutable = new GiKbJpaGelExecutableTable(this);
		}
		if (tableGelExpansion == null || !(tableGelExpansion instanceof GiKbJpaGelExpansionTable)) {
			tableGelExpansion = new GiKbJpaGelExpansionTable(this);
		}
		if (tableGelModifier == null || !(tableGelModifier instanceof GiKbJpaGelModifierTable)) {
			tableGelModifier = new GiKbJpaGelModifierTable(this);
		}
		if (tableGenBind == null || !(tableGenBind instanceof GiKbJpaGenBindTable)) {
			tableGenBind = new GiKbJpaGenBindTable(this);
		}
		if (tableGenFile == null || !(tableGenFile instanceof GiKbJpaGenFileTable)) {
			tableGenFile = new GiKbJpaGenFileTable(this);
		}
	}

	@Override		
	public IGiKbSchema getGiKbSchema() {
		return( IGiKbSchema.getBackingGiKb() );
	}

	@Override
	public void setGiKbSchema(IGiKbSchema schema) {
		IGiKbSchema.setBackingGiKb(schema);
		schema.wireRecConstructors();
	}

	public static GiKbJpaHooksSchema getJpaHooksSchema() {
		return( gikbJpaHooksSchema );
	}

	public static void setJpaHooksSchema(GiKbJpaHooksSchema jpaHooksSchema) {
		gikbJpaHooksSchema = jpaHooksSchema;
	}

	@Override
	public IGiKbFactory getGiKbFactory() {
		return(GiKbJpaSchema.getJpaHooksSchema().getFactoryService());
	}

	@Override
	public GiKbBuffFactoryService getGiKbBuffFactory() {
		return((GiKbBuffFactoryService)(GiKbBuffSchema.getBuffHooksSchema().getFactoryService()));
	}

	public GiKbJpaSchemaService getSchemaService() {
		return( GiKbJpaSchema.getJpaHooksSchema().getSchemaService() );
	}

	public GiKbJpaSchema() {

		tableCluster = null;
		tableDefClass = null;
		tableGelBoilerplate = null;
		tableGelBuiltin = null;
		tableGelCache = null;
		tableGelCall = null;
		tableGelConstrain = null;
		tableGelCounter = null;
		tableGelError = null;
		tableGelExecutable = null;
		tableGelExpansion = null;
		tableGelInstruction = null;
		tableGelIterator = null;
		tableGelModifier = null;
		tableGelPop = null;
		tableGelPrefixLine = null;
		tableGelReference = null;
		tableGelSequence = null;
		tableGelSpread = null;
		tableGelSwitch = null;
		tableGelSwitchLimb = null;
		tableGenBind = null;
		tableGenFile = null;
		tableGenItem = null;
		tableGenIterator = null;
		tableGenReference = null;
		tableGenRule = null;
		tableGenTrunc = null;
		tableHostNode = null;
		tableRuleCart = null;
		tableRuleType = null;
		tableSecApp = null;
		tableSecDevice = null;
		tableSecForm = null;
		tableSecGroup = null;
		tableSecGroupForm = null;
		tableSecGrpInc = null;
		tableSecGrpMemb = null;
		tableSecSession = null;
		tableSecUser = null;
		tableSysCluster = null;
		tableTSecGroup = null;
		tableTSecGrpInc = null;
		tableTSecGrpMemb = null;
		tableTenant = null;
		tableTool = null;
		tableToolSet = null;
	}

	@Override
	public IGiKbSchema newSchema() {
		throw new CFMustOverrideException( getClass(), "newSchema" );
	}

	@Override
	public short nextDefClassIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextDefClassIdGen" );
	}

	@Override
	public short nextRuleTypeIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextRuleTypeIdGen" );
	}

	@Override
	public short nextToolIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextToolIdGen" );
	}

	@Override
	public short nextToolSetIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextToolSetIdGen" );
	}

	@Override
	public long nextClusterIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextClusterIdGen" );
	}

	@Override
	public long nextTenantIdGen() {
		throw new CFNotImplementedYetException( getClass(), "nextTenantIdGen" );
	}

	@Override
	public UUID nextSecSessionIdGen() {
		UUID retval = UUID.randomUUID();
		return( retval );
	}

	@Override
	public UUID nextSecUserIdGen() {
		UUID retval = UUID.randomUUID();
		return( retval );
	}

	public IGiKbClusterTable getTableCluster() {
		return( tableCluster );
	}

	public void setTableCluster( IGiKbClusterTable value ) {
		tableCluster = value;
	}

	public IGiKbDefClassTable getTableDefClass() {
		return( tableDefClass );
	}

	public void setTableDefClass( IGiKbDefClassTable value ) {
		tableDefClass = value;
	}

	public IGiKbGelBoilerplateTable getTableGelBoilerplate() {
		return( tableGelBoilerplate );
	}

	public void setTableGelBoilerplate( IGiKbGelBoilerplateTable value ) {
		tableGelBoilerplate = value;
	}

	public IGiKbGelBuiltinTable getTableGelBuiltin() {
		return( tableGelBuiltin );
	}

	public void setTableGelBuiltin( IGiKbGelBuiltinTable value ) {
		tableGelBuiltin = value;
	}

	public IGiKbGelCacheTable getTableGelCache() {
		return( tableGelCache );
	}

	public void setTableGelCache( IGiKbGelCacheTable value ) {
		tableGelCache = value;
	}

	public IGiKbGelCallTable getTableGelCall() {
		return( tableGelCall );
	}

	public void setTableGelCall( IGiKbGelCallTable value ) {
		tableGelCall = value;
	}

	public IGiKbGelConstrainTable getTableGelConstrain() {
		return( tableGelConstrain );
	}

	public void setTableGelConstrain( IGiKbGelConstrainTable value ) {
		tableGelConstrain = value;
	}

	public IGiKbGelCounterTable getTableGelCounter() {
		return( tableGelCounter );
	}

	public void setTableGelCounter( IGiKbGelCounterTable value ) {
		tableGelCounter = value;
	}

	public IGiKbGelErrorTable getTableGelError() {
		return( tableGelError );
	}

	public void setTableGelError( IGiKbGelErrorTable value ) {
		tableGelError = value;
	}

	public IGiKbGelExecutableTable getTableGelExecutable() {
		return( tableGelExecutable );
	}

	public void setTableGelExecutable( IGiKbGelExecutableTable value ) {
		tableGelExecutable = value;
	}

	public IGiKbGelExpansionTable getTableGelExpansion() {
		return( tableGelExpansion );
	}

	public void setTableGelExpansion( IGiKbGelExpansionTable value ) {
		tableGelExpansion = value;
	}

	public IGiKbGelInstructionTable getTableGelInstruction() {
		return( tableGelInstruction );
	}

	public void setTableGelInstruction( IGiKbGelInstructionTable value ) {
		tableGelInstruction = value;
	}

	public IGiKbGelIteratorTable getTableGelIterator() {
		return( tableGelIterator );
	}

	public void setTableGelIterator( IGiKbGelIteratorTable value ) {
		tableGelIterator = value;
	}

	public IGiKbGelModifierTable getTableGelModifier() {
		return( tableGelModifier );
	}

	public void setTableGelModifier( IGiKbGelModifierTable value ) {
		tableGelModifier = value;
	}

	public IGiKbGelPopTable getTableGelPop() {
		return( tableGelPop );
	}

	public void setTableGelPop( IGiKbGelPopTable value ) {
		tableGelPop = value;
	}

	public IGiKbGelPrefixLineTable getTableGelPrefixLine() {
		return( tableGelPrefixLine );
	}

	public void setTableGelPrefixLine( IGiKbGelPrefixLineTable value ) {
		tableGelPrefixLine = value;
	}

	public IGiKbGelReferenceTable getTableGelReference() {
		return( tableGelReference );
	}

	public void setTableGelReference( IGiKbGelReferenceTable value ) {
		tableGelReference = value;
	}

	public IGiKbGelSequenceTable getTableGelSequence() {
		return( tableGelSequence );
	}

	public void setTableGelSequence( IGiKbGelSequenceTable value ) {
		tableGelSequence = value;
	}

	public IGiKbGelSpreadTable getTableGelSpread() {
		return( tableGelSpread );
	}

	public void setTableGelSpread( IGiKbGelSpreadTable value ) {
		tableGelSpread = value;
	}

	public IGiKbGelSwitchTable getTableGelSwitch() {
		return( tableGelSwitch );
	}

	public void setTableGelSwitch( IGiKbGelSwitchTable value ) {
		tableGelSwitch = value;
	}

	public IGiKbGelSwitchLimbTable getTableGelSwitchLimb() {
		return( tableGelSwitchLimb );
	}

	public void setTableGelSwitchLimb( IGiKbGelSwitchLimbTable value ) {
		tableGelSwitchLimb = value;
	}

	public IGiKbGenBindTable getTableGenBind() {
		return( tableGenBind );
	}

	public void setTableGenBind( IGiKbGenBindTable value ) {
		tableGenBind = value;
	}

	public IGiKbGenFileTable getTableGenFile() {
		return( tableGenFile );
	}

	public void setTableGenFile( IGiKbGenFileTable value ) {
		tableGenFile = value;
	}

	public IGiKbGenItemTable getTableGenItem() {
		return( tableGenItem );
	}

	public void setTableGenItem( IGiKbGenItemTable value ) {
		tableGenItem = value;
	}

	public IGiKbGenIteratorTable getTableGenIterator() {
		return( tableGenIterator );
	}

	public void setTableGenIterator( IGiKbGenIteratorTable value ) {
		tableGenIterator = value;
	}

	public IGiKbGenReferenceTable getTableGenReference() {
		return( tableGenReference );
	}

	public void setTableGenReference( IGiKbGenReferenceTable value ) {
		tableGenReference = value;
	}

	public IGiKbGenRuleTable getTableGenRule() {
		return( tableGenRule );
	}

	public void setTableGenRule( IGiKbGenRuleTable value ) {
		tableGenRule = value;
	}

	public IGiKbGenTruncTable getTableGenTrunc() {
		return( tableGenTrunc );
	}

	public void setTableGenTrunc( IGiKbGenTruncTable value ) {
		tableGenTrunc = value;
	}

	public IGiKbHostNodeTable getTableHostNode() {
		return( tableHostNode );
	}

	public void setTableHostNode( IGiKbHostNodeTable value ) {
		tableHostNode = value;
	}

	public IGiKbRuleCartTable getTableRuleCart() {
		return( tableRuleCart );
	}

	public void setTableRuleCart( IGiKbRuleCartTable value ) {
		tableRuleCart = value;
	}

	public IGiKbRuleTypeTable getTableRuleType() {
		return( tableRuleType );
	}

	public void setTableRuleType( IGiKbRuleTypeTable value ) {
		tableRuleType = value;
	}

	public IGiKbSecAppTable getTableSecApp() {
		return( tableSecApp );
	}

	public void setTableSecApp( IGiKbSecAppTable value ) {
		tableSecApp = value;
	}

	public IGiKbSecDeviceTable getTableSecDevice() {
		return( tableSecDevice );
	}

	public void setTableSecDevice( IGiKbSecDeviceTable value ) {
		tableSecDevice = value;
	}

	public IGiKbSecFormTable getTableSecForm() {
		return( tableSecForm );
	}

	public void setTableSecForm( IGiKbSecFormTable value ) {
		tableSecForm = value;
	}

	public IGiKbSecGroupTable getTableSecGroup() {
		return( tableSecGroup );
	}

	public void setTableSecGroup( IGiKbSecGroupTable value ) {
		tableSecGroup = value;
	}

	public IGiKbSecGroupFormTable getTableSecGroupForm() {
		return( tableSecGroupForm );
	}

	public void setTableSecGroupForm( IGiKbSecGroupFormTable value ) {
		tableSecGroupForm = value;
	}

	public IGiKbSecGrpIncTable getTableSecGrpInc() {
		return( tableSecGrpInc );
	}

	public void setTableSecGrpInc( IGiKbSecGrpIncTable value ) {
		tableSecGrpInc = value;
	}

	public IGiKbSecGrpMembTable getTableSecGrpMemb() {
		return( tableSecGrpMemb );
	}

	public void setTableSecGrpMemb( IGiKbSecGrpMembTable value ) {
		tableSecGrpMemb = value;
	}

	public IGiKbSecSessionTable getTableSecSession() {
		return( tableSecSession );
	}

	public void setTableSecSession( IGiKbSecSessionTable value ) {
		tableSecSession = value;
	}

	public IGiKbSecUserTable getTableSecUser() {
		return( tableSecUser );
	}

	public void setTableSecUser( IGiKbSecUserTable value ) {
		tableSecUser = value;
	}

	public IGiKbSysClusterTable getTableSysCluster() {
		return( tableSysCluster );
	}

	public void setTableSysCluster( IGiKbSysClusterTable value ) {
		tableSysCluster = value;
	}

	public IGiKbTSecGroupTable getTableTSecGroup() {
		return( tableTSecGroup );
	}

	public void setTableTSecGroup( IGiKbTSecGroupTable value ) {
		tableTSecGroup = value;
	}

	public IGiKbTSecGrpIncTable getTableTSecGrpInc() {
		return( tableTSecGrpInc );
	}

	public void setTableTSecGrpInc( IGiKbTSecGrpIncTable value ) {
		tableTSecGrpInc = value;
	}

	public IGiKbTSecGrpMembTable getTableTSecGrpMemb() {
		return( tableTSecGrpMemb );
	}

	public void setTableTSecGrpMemb( IGiKbTSecGrpMembTable value ) {
		tableTSecGrpMemb = value;
	}

	public IGiKbTenantTable getTableTenant() {
		return( tableTenant );
	}

	public void setTableTenant( IGiKbTenantTable value ) {
		tableTenant = value;
	}

	public IGiKbToolTable getTableTool() {
		return( tableTool );
	}

	public void setTableTool( IGiKbToolTable value ) {
		tableTool = value;
	}

	public IGiKbToolSetTable getTableToolSet() {
		return( tableToolSet );
	}

	public void setTableToolSet( IGiKbToolSetTable value ) {
		tableToolSet = value;
	}

	public void bootstrapSchema(GiKbPubTableData tableData[]) {
		getSchemaService().bootstrapSchema(tableData);
	}

	public void bootstrapAllTablesSecurity(CFDbKeyHash256 clusterId, CFDbKeyHash256 tenantId, GiKbPubTableData tableData[]) {
		getSchemaService().bootstrapAllTablesSecurity(clusterId, tenantId, tableData);
	}
}
