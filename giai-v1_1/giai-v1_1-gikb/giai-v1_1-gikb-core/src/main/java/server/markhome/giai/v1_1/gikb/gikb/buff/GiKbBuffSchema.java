// Description: Java 25 buffer implementation of a GiKb schema.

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
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.GiKbBuffHooksSchema;

public class GiKbBuffSchema
	implements IGiKbSchema
{
	private static GiKbBuffHooksSchema gikbBuffHooksSchema = null;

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
					IGiKbCluster ret = new GiKbBuffCluster();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbCluster.CLASS_CODE)[" + IGiKbCluster.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbHostNode.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbHostNode ret = new GiKbBuffHostNode();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbHostNode.CLASS_CODE)[" + IGiKbHostNode.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecApp.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecApp ret = new GiKbBuffSecApp();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecApp.CLASS_CODE)[" + IGiKbSecApp.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecDevice.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecDevice ret = new GiKbBuffSecDevice();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecDevice.CLASS_CODE)[" + IGiKbSecDevice.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecForm.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecForm ret = new GiKbBuffSecForm();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecForm.CLASS_CODE)[" + IGiKbSecForm.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGroup.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecGroup ret = new GiKbBuffSecGroup();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGroup.CLASS_CODE)[" + IGiKbSecGroup.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGroupForm.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecGroupForm ret = new GiKbBuffSecGroupForm();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGroupForm.CLASS_CODE)[" + IGiKbSecGroupForm.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGrpInc.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecGrpInc ret = new GiKbBuffSecGrpInc();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGrpInc.CLASS_CODE)[" + IGiKbSecGrpInc.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGrpMemb.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecGrpMemb ret = new GiKbBuffSecGrpMemb();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecGrpMemb.CLASS_CODE)[" + IGiKbSecGrpMemb.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecSession.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecSession ret = new GiKbBuffSecSession();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecSession.CLASS_CODE)[" + IGiKbSecSession.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecUser.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSecUser ret = new GiKbBuffSecUser();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSecUser.CLASS_CODE)[" + IGiKbSecUser.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbSysCluster.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbSysCluster ret = new GiKbBuffSysCluster();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbSysCluster.CLASS_CODE)[" + IGiKbSysCluster.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbTenant.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbTenant ret = new GiKbBuffTenant();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbTenant.CLASS_CODE)[" + IGiKbTenant.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGroup.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbTSecGroup ret = new GiKbBuffTSecGroup();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGroup.CLASS_CODE)[" + IGiKbTSecGroup.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGrpInc.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbTSecGrpInc ret = new GiKbBuffTSecGrpInc();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGrpInc.CLASS_CODE)[" + IGiKbTSecGrpInc.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGrpMemb.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbTSecGrpMemb ret = new GiKbBuffTSecGrpMemb();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbTSecGrpMemb.CLASS_CODE)[" + IGiKbTSecGrpMemb.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbDefClass.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbDefClass ret = new GiKbBuffDefClass();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbDefClass.CLASS_CODE)[" + IGiKbDefClass.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCache.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelCache ret = new GiKbBuffGelCache();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCache.CLASS_CODE)[" + IGiKbGelCache.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelInstruction.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelInstruction ret = new GiKbBuffGelInstruction();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelInstruction.CLASS_CODE)[" + IGiKbGelInstruction.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelIterator.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelIterator ret = new GiKbBuffGelIterator();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelIterator.CLASS_CODE)[" + IGiKbGelIterator.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSpread.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelSpread ret = new GiKbBuffGelSpread();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSpread.CLASS_CODE)[" + IGiKbGelSpread.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelPop.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelPop ret = new GiKbBuffGelPop();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelPop.CLASS_CODE)[" + IGiKbGelPop.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelPrefixLine.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelPrefixLine ret = new GiKbBuffGelPrefixLine();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelPrefixLine.CLASS_CODE)[" + IGiKbGelPrefixLine.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelReference.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelReference ret = new GiKbBuffGelReference();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelReference.CLASS_CODE)[" + IGiKbGelReference.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCall.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelCall ret = new GiKbBuffGelCall();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCall.CLASS_CODE)[" + IGiKbGelCall.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSequence.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelSequence ret = new GiKbBuffGelSequence();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSequence.CLASS_CODE)[" + IGiKbGelSequence.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSwitch.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelSwitch ret = new GiKbBuffGelSwitch();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSwitch.CLASS_CODE)[" + IGiKbGelSwitch.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSwitchLimb.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelSwitchLimb ret = new GiKbBuffGelSwitchLimb();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelSwitchLimb.CLASS_CODE)[" + IGiKbGelSwitchLimb.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenItem.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenItem ret = new GiKbBuffGenItem();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenItem.CLASS_CODE)[" + IGiKbGenItem.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenIterator.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenIterator ret = new GiKbBuffGenIterator();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenIterator.CLASS_CODE)[" + IGiKbGenIterator.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenReference.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenReference ret = new GiKbBuffGenReference();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenReference.CLASS_CODE)[" + IGiKbGenReference.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenRule.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenRule ret = new GiKbBuffGenRule();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenRule.CLASS_CODE)[" + IGiKbGenRule.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenTrunc.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenTrunc ret = new GiKbBuffGenTrunc();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenTrunc.CLASS_CODE)[" + IGiKbGenTrunc.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbRuleCart.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbRuleCart ret = new GiKbBuffRuleCart();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbRuleCart.CLASS_CODE)[" + IGiKbRuleCart.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbRuleType.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbRuleType ret = new GiKbBuffRuleType();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbRuleType.CLASS_CODE)[" + IGiKbRuleType.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbTool.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbTool ret = new GiKbBuffTool();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbTool.CLASS_CODE)[" + IGiKbTool.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbToolSet.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbToolSet ret = new GiKbBuffToolSet();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbToolSet.CLASS_CODE)[" + IGiKbToolSet.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelBoilerplate.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelBoilerplate ret = new GiKbBuffGelBoilerplate();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelBoilerplate.CLASS_CODE)[" + IGiKbGelBoilerplate.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelError.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelError ret = new GiKbBuffGelError();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelError.CLASS_CODE)[" + IGiKbGelError.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelBuiltin.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelBuiltin ret = new GiKbBuffGelBuiltin();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelBuiltin.CLASS_CODE)[" + IGiKbGelBuiltin.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelConstrain.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelConstrain ret = new GiKbBuffGelConstrain();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelConstrain.CLASS_CODE)[" + IGiKbGelConstrain.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCounter.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelCounter ret = new GiKbBuffGelCounter();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelCounter.CLASS_CODE)[" + IGiKbGelCounter.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelExecutable.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelExecutable ret = new GiKbBuffGelExecutable();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelExecutable.CLASS_CODE)[" + IGiKbGelExecutable.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelExpansion.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelExpansion ret = new GiKbBuffGelExpansion();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelExpansion.CLASS_CODE)[" + IGiKbGelExpansion.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelModifier.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGelModifier ret = new GiKbBuffGelModifier();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGelModifier.CLASS_CODE)[" + IGiKbGelModifier.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenBind.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenBind ret = new GiKbBuffGenBind();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenBind.CLASS_CODE)[" + IGiKbGenBind.CLASS_CODE + "]");
		}
	
		entry = IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenFile.CLASS_CODE);
		if (entry != null) {
			entry.setBackingRecConstructor( new BackingRecConstructor() {
				@Override
				public Object instantiate() {
					IGiKbGenFile ret = new GiKbBuffGenFile();
					return(ret);
				}
			});
		}
		else {
			throw new CFNullArgumentException(GiKbBuffSchema.class, "wireRecConstructors", 0, "IGiKbSchema.getClassMapByBackingClassCode(IGiKbGenFile.CLASS_CODE)[" + IGiKbGenFile.CLASS_CODE + "]");
		}
	
	}

	@Override
	public void wireTableTableInstances() {
		throw new CFMustOverrideException(getClass(), "wireTableTableInstances");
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

	public static GiKbBuffHooksSchema getBuffHooksSchema() {
		return( gikbBuffHooksSchema );
	}

	public static void setBuffHooksSchema(GiKbBuffHooksSchema buffHooksSchema) {
		gikbBuffHooksSchema = buffHooksSchema;
	}

	@Override
	public IGiKbFactory getGiKbFactory() {
		return(GiKbBuffSchema.getBuffHooksSchema().getFactoryService());
	}

	@Override
	public GiKbBuffFactoryService getGiKbBuffFactory() {
		return((GiKbBuffFactoryService)(GiKbBuffSchema.getBuffHooksSchema().getFactoryService()));
	}

	public GiKbBuffSchema() {

	tableCluster = null; // new GiKbBuffClusterTable();
	tableDefClass = null; // new GiKbBuffDefClassTable();
	tableGelBoilerplate = null; // new GiKbBuffGelBoilerplateTable();
	tableGelBuiltin = null; // new GiKbBuffGelBuiltinTable();
	tableGelCache = null; // new GiKbBuffGelCacheTable();
	tableGelCall = null; // new GiKbBuffGelCallTable();
	tableGelConstrain = null; // new GiKbBuffGelConstrainTable();
	tableGelCounter = null; // new GiKbBuffGelCounterTable();
	tableGelError = null; // new GiKbBuffGelErrorTable();
	tableGelExecutable = null; // new GiKbBuffGelExecutableTable();
	tableGelExpansion = null; // new GiKbBuffGelExpansionTable();
	tableGelInstruction = null; // new GiKbBuffGelInstructionTable();
	tableGelIterator = null; // new GiKbBuffGelIteratorTable();
	tableGelModifier = null; // new GiKbBuffGelModifierTable();
	tableGelPop = null; // new GiKbBuffGelPopTable();
	tableGelPrefixLine = null; // new GiKbBuffGelPrefixLineTable();
	tableGelReference = null; // new GiKbBuffGelReferenceTable();
	tableGelSequence = null; // new GiKbBuffGelSequenceTable();
	tableGelSpread = null; // new GiKbBuffGelSpreadTable();
	tableGelSwitch = null; // new GiKbBuffGelSwitchTable();
	tableGelSwitchLimb = null; // new GiKbBuffGelSwitchLimbTable();
	tableGenBind = null; // new GiKbBuffGenBindTable();
	tableGenFile = null; // new GiKbBuffGenFileTable();
	tableGenItem = null; // new GiKbBuffGenItemTable();
	tableGenIterator = null; // new GiKbBuffGenIteratorTable();
	tableGenReference = null; // new GiKbBuffGenReferenceTable();
	tableGenRule = null; // new GiKbBuffGenRuleTable();
	tableGenTrunc = null; // new GiKbBuffGenTruncTable();
	tableHostNode = null; // new GiKbBuffHostNodeTable();
	tableRuleCart = null; // new GiKbBuffRuleCartTable();
	tableRuleType = null; // new GiKbBuffRuleTypeTable();
	tableSecApp = null; // new GiKbBuffSecAppTable();
	tableSecDevice = null; // new GiKbBuffSecDeviceTable();
	tableSecForm = null; // new GiKbBuffSecFormTable();
	tableSecGroup = null; // new GiKbBuffSecGroupTable();
	tableSecGroupForm = null; // new GiKbBuffSecGroupFormTable();
	tableSecGrpInc = null; // new GiKbBuffSecGrpIncTable();
	tableSecGrpMemb = null; // new GiKbBuffSecGrpMembTable();
	tableSecSession = null; // new GiKbBuffSecSessionTable();
	tableSecUser = null; // new GiKbBuffSecUserTable();
	tableSysCluster = null; // new GiKbBuffSysClusterTable();
	tableTSecGroup = null; // new GiKbBuffTSecGroupTable();
	tableTSecGrpInc = null; // new GiKbBuffTSecGrpIncTable();
	tableTSecGrpMemb = null; // new GiKbBuffTSecGrpMembTable();
	tableTenant = null; // new GiKbBuffTenantTable();
	tableTool = null; // new GiKbBuffToolTable();
	tableToolSet = null; // new GiKbBuffToolSetTable();
	}

	public IGiKbSchema newSchema() {
		throw new CFMustOverrideException( getClass(), "newSchema" );
	}

	/**
	 *	Get the next DefClassIdGen identifier.
	 *
	 *	@return	The next DefClassIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public short nextDefClassIdGen() {
		throw new CFMustOverrideException(getClass(), "nextDefClassIdGen");
	}

	/**
	 *	Get the next RuleTypeIdGen identifier.
	 *
	 *	@return	The next RuleTypeIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public short nextRuleTypeIdGen() {
		throw new CFMustOverrideException(getClass(), "nextRuleTypeIdGen");
	}

	/**
	 *	Get the next ToolIdGen identifier.
	 *
	 *	@return	The next ToolIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public short nextToolIdGen() {
		throw new CFMustOverrideException(getClass(), "nextToolIdGen");
	}

	/**
	 *	Get the next ToolSetIdGen identifier.
	 *
	 *	@return	The next ToolSetIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public short nextToolSetIdGen() {
		throw new CFMustOverrideException(getClass(), "nextToolSetIdGen");
	}

	/**
	 *	Get the next ClusterIdGen identifier.
	 *
	 *	@return	The next ClusterIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public long nextClusterIdGen() {
		throw new CFMustOverrideException(getClass(), "nextClusterIdGen");
	}

	/**
	 *	Get the next TenantIdGen identifier.
	 *
	 *	@return	The next TenantIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public long nextTenantIdGen() {
		throw new CFMustOverrideException(getClass(), "nextTenantIdGen");
	}

	/**
	 *	Get the next SecSessionIdGen identifier.
	 *
	 *	@return	The next SecSessionIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public UUID nextSecSessionIdGen() {
		throw new CFMustOverrideException(getClass(), "nextSecSessionIdGen");
	}

	/**
	 *	Get the next SecUserIdGen identifier.
	 *
	 *	@return	The next SecUserIdGen identifier.
	 *
	 *	@throws CFNotSupportedException thrown by client-side implementations.
	 */
	public UUID nextSecUserIdGen() {
		throw new CFMustOverrideException(getClass(), "nextSecUserIdGen");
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

	public static String xmlEncodeString( String val ) {
		StringBuffer buff = new StringBuffer();
		int len = val.length();
		for( int idx = 0; idx < len; idx ++ ) {
			char c = val.charAt( idx );
			switch( c ) {
				case '&':
					buff.append( "&amp;" );
					break;
				case '<':
					buff.append( "&lt;" );
					break;
				case '>':
					buff.append( "&gt;" );
					break;
				case '"':
					buff.append( "&quot;" );
					break;
				case '\'':
					buff.append( "&apos;" );
					break;
				default:
					buff.append( c );
					break;
			}
		}
		return( buff.toString() );
	}

	public void bootstrapSchema(GiKbPubTableData tableData[]) {
	}
	
	public void bootstrapAllTablesSecurity(CFDbKeyHash256 clusterId, CFDbKeyHash256 tenantId, GiKbPubTableData tableData[]) {
	}
}
