// Description: Java 25 implementation of a ToolSet buffer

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

public class GiKbBuffToolSet
	implements IGiKbToolSet, Comparable<Object>, Serializable
{
	protected short requiredId;
	protected int requiredRevision;
	protected String requiredName;
	protected String optionalDescr;
	protected String optionalRevisionString;
	protected boolean requiredIsSupported;
	protected boolean requiredGenerate;
	protected short requiredToolId0;
	protected Short optionalToolId1;
	protected Short optionalToolId2;
	protected Short optionalToolId3;
	protected Short optionalToolId4;
	protected Short optionalToolId5;
	protected Short optionalToolId6;
	protected Short optionalToolId7;

	public GiKbBuffToolSet() {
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
	public $implCommaIJavaOptAtomType$ getPKey() {
		return (requiredId);
	}

	@Override
	public void setPKey($implCommaIJavaOptAtomType$ requiredId) {
		if(requiredId != null) {
			this.requiredId = requiredId;
		}
	}

	@Override
	public short getRequiredId() {
		return(requiredId);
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
		if( value > IGiKbToolSet.ID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredId",
				1,
				"value",
				value,
				IGiKbToolSet.ID_MAX_VALUE );
		}
		requiredId = value;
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
		return( IGiKbToolSet.CLASS_CODE );
	}

	@Override
	public IGiKbTool getRequiredLookupTool0() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredLookupTool0", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredLookupTool0", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredToolId0());
		return(targetRec);
	}

	@Override
	public IGiKbTool getRequiredLookupTool0() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredLookupTool0", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredLookupTool0", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredToolId0());
		return(targetRec);
	}

	@Override
	public IGiKbTool getRequiredLookupTool0() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredLookupTool0", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getRequiredLookupTool0", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbPubTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getRequiredToolId0());
		return(targetRec);
	}

	@Override
	public void setRequiredLookupTool0(short argToolId0) {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredLookupTool0-args", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredLookupTool0", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTool found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId0);
		if (found == null) {
			throw new CFNullArgumentException(getClass(), "setRequiredLookupTool0-args", 0, "found");
		}
		else if ((found instanceof IGiKbTool) || (found instanceof IGiKbProtTool) || (found instanceof IGiKbPubTool)) {
		requiredToolId0 = argToolId0;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setRequiredLookupTool0-args", "found", found, "IGiKbToolIGiKbProtToolIGiKbPubTool");
		}
	}

	@Override
	public void setRequiredLookupTool0(IGiKbTool argObj) {
		if(argObj == null) {
			throw new CFNullArgumentException(getClass(), "setLookupTool0", 1, "argObj");
		}
		else {
			setRequiredToolId0(argObj.getRequiredId());
		}
	}

	@Override
	public IGiKbTool getOptionalLookupTool1() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool1", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool1", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId1());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool1() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool1", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool1", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId1());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool1() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool1", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool1", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbPubTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId1());
		return(targetRec);
	}

	@Override
	public void setOptionalLookupTool1(Short argToolId1) {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool1-args", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool1", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTool found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId1);
		if (found == null || (found != null && ((found instanceof IGiKbTool) || (found instanceof IGiKbProtTool) || (found instanceof IGiKbPubTool)))) {
		optionalToolId1 = argToolId1;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupTool1-args", "found", found, "IGiKbToolIGiKbProtToolIGiKbPubTool");
		}
	}

	@Override
	public void setOptionalLookupTool1(IGiKbTool argObj) {
		if(argObj == null) {
			setOptionalToolId1(null);
		}
		else {
			setOptionalToolId1(argObj.getRequiredId());
		}
	}

	@Override
	public IGiKbTool getOptionalLookupTool2() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool2", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool2", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId2());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool2() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool2", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool2", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId2());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool2() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool2", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool2", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbPubTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId2());
		return(targetRec);
	}

	@Override
	public void setOptionalLookupTool2(Short argToolId2) {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool2-args", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool2", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTool found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId2);
		if (found == null || (found != null && ((found instanceof IGiKbTool) || (found instanceof IGiKbProtTool) || (found instanceof IGiKbPubTool)))) {
		optionalToolId2 = argToolId2;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupTool2-args", "found", found, "IGiKbToolIGiKbProtToolIGiKbPubTool");
		}
	}

	@Override
	public void setOptionalLookupTool2(IGiKbTool argObj) {
		if(argObj == null) {
			setOptionalToolId2(null);
		}
		else {
			setOptionalToolId2(argObj.getRequiredId());
		}
	}

	@Override
	public IGiKbTool getOptionalLookupTool3() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool3", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool3", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId3());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool3() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool3", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool3", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId3());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool3() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool3", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool3", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbPubTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId3());
		return(targetRec);
	}

	@Override
	public void setOptionalLookupTool3(Short argToolId3) {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool3-args", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool3", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTool found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId3);
		if (found == null || (found != null && ((found instanceof IGiKbTool) || (found instanceof IGiKbProtTool) || (found instanceof IGiKbPubTool)))) {
		optionalToolId3 = argToolId3;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupTool3-args", "found", found, "IGiKbToolIGiKbProtToolIGiKbPubTool");
		}
	}

	@Override
	public void setOptionalLookupTool3(IGiKbTool argObj) {
		if(argObj == null) {
			setOptionalToolId3(null);
		}
		else {
			setOptionalToolId3(argObj.getRequiredId());
		}
	}

	@Override
	public IGiKbTool getOptionalLookupTool4() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool4", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool4", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId4());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool4() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool4", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool4", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId4());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool4() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool4", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool4", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbPubTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId4());
		return(targetRec);
	}

	@Override
	public void setOptionalLookupTool4(Short argToolId4) {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool4-args", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool4", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTool found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId4);
		if (found == null || (found != null && ((found instanceof IGiKbTool) || (found instanceof IGiKbProtTool) || (found instanceof IGiKbPubTool)))) {
		optionalToolId4 = argToolId4;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupTool4-args", "found", found, "IGiKbToolIGiKbProtToolIGiKbPubTool");
		}
	}

	@Override
	public void setOptionalLookupTool4(IGiKbTool argObj) {
		if(argObj == null) {
			setOptionalToolId4(null);
		}
		else {
			setOptionalToolId4(argObj.getRequiredId());
		}
	}

	@Override
	public IGiKbTool getOptionalLookupTool5() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool5", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool5", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId5());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool5() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool5", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool5", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId5());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool5() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool5", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool5", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbPubTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId5());
		return(targetRec);
	}

	@Override
	public void setOptionalLookupTool5(Short argToolId5) {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool5-args", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool5", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTool found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId5);
		if (found == null || (found != null && ((found instanceof IGiKbTool) || (found instanceof IGiKbProtTool) || (found instanceof IGiKbPubTool)))) {
		optionalToolId5 = argToolId5;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupTool5-args", "found", found, "IGiKbToolIGiKbProtToolIGiKbPubTool");
		}
	}

	@Override
	public void setOptionalLookupTool5(IGiKbTool argObj) {
		if(argObj == null) {
			setOptionalToolId5(null);
		}
		else {
			setOptionalToolId5(argObj.getRequiredId());
		}
	}

	@Override
	public IGiKbTool getOptionalLookupTool6() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool6", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool6", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId6());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool6() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool6", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool6", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId6());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool6() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool6", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool6", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbPubTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId6());
		return(targetRec);
	}

	@Override
	public void setOptionalLookupTool6(Short argToolId6) {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool6-args", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool6", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTool found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId6);
		if (found == null || (found != null && ((found instanceof IGiKbTool) || (found instanceof IGiKbProtTool) || (found instanceof IGiKbPubTool)))) {
		optionalToolId6 = argToolId6;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupTool6-args", "found", found, "IGiKbToolIGiKbProtToolIGiKbPubTool");
		}
	}

	@Override
	public void setOptionalLookupTool6(IGiKbTool argObj) {
		if(argObj == null) {
			setOptionalToolId6(null);
		}
		else {
			setOptionalToolId6(argObj.getRequiredId());
		}
	}

	@Override
	public IGiKbTool getOptionalLookupTool7() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool7", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool7", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId7());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool7() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool7", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool7", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId7());
		return(targetRec);
	}

	@Override
	public IGiKbTool getOptionalLookupTool7() {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool7", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "getOptionalLookupTool7", 0, "IGiKbSchema.getBackingGiKb().getTableTool()");
		}
		IGiKbPubTool targetRec = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), getOptionalToolId7());
		return(targetRec);
	}

	@Override
	public void setOptionalLookupTool7(Short argToolId7) {
		IGiKbSchema targetBackingGiKb = IGiKbSchema.getBackingGiKb();
		if (targetBackingGiKb == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool7-args", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbToolTable targetTable = targetBackingGiKb.getTableTool();
		if (targetTable == null) {
			throw new CFNullArgumentException(getClass(), "setOptionalLookupTool7", 0, "IGiKbSchema.getBackingGiKb()");
		}
		IGiKbTool found = targetTable.readDerived(IGiKbSchema.getAuthorizationCallback().getEffectiveAuthorization(), argToolId7);
		if (found == null || (found != null && ((found instanceof IGiKbTool) || (found instanceof IGiKbProtTool) || (found instanceof IGiKbPubTool)))) {
		optionalToolId7 = argToolId7;
		}
		else {
			throw new CFUnsupportedClassException(getClass(), "setOptionalLookupTool7-args", "found", found, "IGiKbToolIGiKbProtToolIGiKbPubTool");
		}
	}

	@Override
	public void setOptionalLookupTool7(IGiKbTool argObj) {
		if(argObj == null) {
			setOptionalToolId7(null);
		}
		else {
			setOptionalToolId7(argObj.getRequiredId());
		}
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
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbToolSet rhs ) {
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
		else if( obj instanceof IGiKbToolSetH rhs ) {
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
		else if( obj instanceof IGiKbToolSetHPKey ) {
			IGiKbToolSetHPKey rhs = (IGiKbToolSetHPKey)obj;
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbToolSetByNameIdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool0IdxKey rhs ) {
			if( getRequiredToolId0() != rhs.getRequiredToolId0() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbToolSetByTool1IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool2IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool3IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool4IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool5IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool6IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool7IdxKey rhs ) {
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
		else if( obj instanceof IGiKbProtToolSet rhs ) {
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
		else if( obj instanceof IGiKbProtToolSetH rhs ) {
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
		else if( obj instanceof IGiKbProtToolSetHPKey rhs ) {
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbToolSetByNameIdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool0IdxKey rhs ) {
			if( getRequiredToolId0() != rhs.getRequiredToolId0() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbToolSetByTool1IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool2IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool3IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool4IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool5IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool6IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool7IdxKey rhs ) {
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
		else if( obj instanceof IGiKbPubToolSet rhs ) {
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
		else if( obj instanceof IGiKbPubToolSetH rhs ) {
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
		else if( obj instanceof IGiKbPubToolSetHPKey rhs ) {
			if( getRequiredId() != rhs.getRequiredId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbToolSetByNameIdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool0IdxKey rhs ) {
			if( getRequiredToolId0() != rhs.getRequiredToolId0() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbToolSetByTool1IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool2IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool3IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool4IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool5IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool6IdxKey rhs ) {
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
		else if( obj instanceof IGiKbToolSetByTool7IdxKey rhs ) {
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
		int hashCode = 0;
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
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbToolSet rhs ) {
			cmp = 0;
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
		else if( obj instanceof IGiKbToolSetHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbToolSetH rhs ) {
			cmp = 0;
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
		else if( obj instanceof IGiKbToolSetByNameIdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbToolSetByTool0IdxKey rhs ) {
			if( getRequiredToolId0() < rhs.getRequiredToolId0() ) {
				return( -1 );
			}
			else if( getRequiredToolId0() > rhs.getRequiredToolId0() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbToolSetByTool1IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbToolSetByTool2IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbToolSetByTool3IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbToolSetByTool4IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbToolSetByTool5IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbToolSetByTool6IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbToolSetByTool7IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtToolSet rhs ) {
			cmp = 0;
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
		else if( obj instanceof IGiKbProtToolSetHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtToolSetH rhs ) {
			cmp = 0;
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
		else if( obj instanceof IGiKbProtToolSetByNameIdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtToolSetByTool0IdxKey rhs ) {
			if( getRequiredToolId0() < rhs.getRequiredToolId0() ) {
				return( -1 );
			}
			else if( getRequiredToolId0() > rhs.getRequiredToolId0() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtToolSetByTool1IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtToolSetByTool2IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtToolSetByTool3IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtToolSetByTool4IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtToolSetByTool5IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtToolSetByTool6IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbProtToolSetByTool7IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubToolSet rhs ) {
			cmp = 0;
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
		else if( obj instanceof IGiKbPubToolSetHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
			if( getRequiredId() < rhs.getRequiredId() ) {
				return( -1 );
			}
			else if( getRequiredId() > rhs.getRequiredId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubToolSetH rhs ) {
			cmp = 0;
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
		else if( obj instanceof IGiKbPubToolSetByNameIdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubToolSetByTool0IdxKey rhs ) {
			if( getRequiredToolId0() < rhs.getRequiredToolId0() ) {
				return( -1 );
			}
			else if( getRequiredToolId0() > rhs.getRequiredToolId0() ) {
				return( 1 );
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubToolSetByTool1IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubToolSetByTool2IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubToolSetByTool3IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubToolSetByTool4IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubToolSetByTool5IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubToolSetByTool6IdxKey rhs ) {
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
			}			return( 0 );
		}
		else if( obj instanceof IGiKbPubToolSetByTool7IdxKey rhs ) {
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
	public void set( IGiKbProtToolSet src ) {
		setToolSet( src );
	}

	@Override
	public void setToolSet( IGiKbProtToolSet src ) {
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
	public void set( IGiKbProtToolSetH src ) {
		setToolSet( src );
	}

	@Override
	public void setToolSet( IGiKbProtToolSetH src ) {
		setRequiredId(src.getRequiredId());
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
	public void set( IGiKbPubToolSet src ) {
		setToolSet( src );
	}

	@Override
	public void setToolSet( IGiKbPubToolSet src ) {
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
	public void set( IGiKbPubToolSetH src ) {
		setToolSet( src );
	}

	@Override
	public void setToolSet( IGiKbPubToolSetH src ) {
		setRequiredId(src.getRequiredId());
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
		String ret = "<GiKbBuffToolSet" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
