// Description: Java 25 interface for a ToolSet record declementation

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

package server.markhome.giai.v1_1.gikb.gikb;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;

import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

/**
 *	IGiKbToolSet persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbToolSet
{
	public static final short ID_MIN_VALUE = (short)0;
	public static final short TOOLID0_MIN_VALUE = (short)0;
	public static final short TOOLID1_MIN_VALUE = (short)0;
	public static final short TOOLID2_MIN_VALUE = (short)0;
	public static final short TOOLID3_MIN_VALUE = (short)0;
	public static final short TOOLID4_MIN_VALUE = (short)0;
	public static final short TOOLID5_MIN_VALUE = (short)0;
	public static final short TOOLID6_MIN_VALUE = (short)0;
	public static final short TOOLID7_MIN_VALUE = (short)0;
	public static final short ID_MAX_VALUE = (short)32767;
	public static final short TOOLID0_MAX_VALUE = (short)32767;
	public static final short TOOLID1_MAX_VALUE = (short)32767;
	public static final short TOOLID2_MAX_VALUE = (short)32767;
	public static final short TOOLID3_MAX_VALUE = (short)32767;
	public static final short TOOLID4_MAX_VALUE = (short)32767;
	public static final short TOOLID5_MAX_VALUE = (short)32767;
	public static final short TOOLID6_MAX_VALUE = (short)32767;
	public static final short TOOLID7_MAX_VALUE = (short)32767;
	public static final short ID_INIT_VALUE = (short)0;
	public static final String NAME_INIT_VALUE = new String( "" );
	public final static boolean ISSUPPORTED_INIT_VALUE = true;
	public final static boolean GENERATE_INIT_VALUE = true;
	public static final short TOOLID0_INIT_VALUE = (short)0;
	public static final short TOOLID1_INIT_VALUE = (short)0;
	public static final short TOOLID2_INIT_VALUE = (short)0;
	public static final short TOOLID3_INIT_VALUE = (short)0;
	public static final short TOOLID4_INIT_VALUE = (short)0;
	public static final short TOOLID5_INIT_VALUE = (short)0;
	public static final short TOOLID6_INIT_VALUE = (short)0;
	public static final short TOOLID7_INIT_VALUE = (short)0;
	public final static int CLASS_CODE = 0xa928;
	public final static String S_CLASS_CODE = "a928";

	public int getClassCode();

	public $implCommaIJavaOptAtomType$ getPKey();
	public void setPKey($implCommaIJavaOptAtomType$ requiredId);
	public short getRequiredId();
	public void setRequiredId( short value );
	public int getRequiredRevision();
	public void setRequiredRevision( int value );

	public IGiKbTool getRequiredLookupTool0();

	public void setRequiredLookupTool0(short argToolId0);

	public void setRequiredLookupTool0(IGiKbTool argObj);

	public void setRequiredLookupTool0(IGiKbProtTool argObj);

	public void setRequiredLookupTool0(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool1();

	public void setOptionalLookupTool1(Short argToolId1);

	public void setOptionalLookupTool1(IGiKbTool argObj);

	public void setOptionalLookupTool1(IGiKbProtTool argObj);

	public void setOptionalLookupTool1(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool2();

	public void setOptionalLookupTool2(Short argToolId2);

	public void setOptionalLookupTool2(IGiKbTool argObj);

	public void setOptionalLookupTool2(IGiKbProtTool argObj);

	public void setOptionalLookupTool2(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool3();

	public void setOptionalLookupTool3(Short argToolId3);

	public void setOptionalLookupTool3(IGiKbTool argObj);

	public void setOptionalLookupTool3(IGiKbProtTool argObj);

	public void setOptionalLookupTool3(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool4();

	public void setOptionalLookupTool4(Short argToolId4);

	public void setOptionalLookupTool4(IGiKbTool argObj);

	public void setOptionalLookupTool4(IGiKbProtTool argObj);

	public void setOptionalLookupTool4(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool5();

	public void setOptionalLookupTool5(Short argToolId5);

	public void setOptionalLookupTool5(IGiKbTool argObj);

	public void setOptionalLookupTool5(IGiKbProtTool argObj);

	public void setOptionalLookupTool5(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool6();

	public void setOptionalLookupTool6(Short argToolId6);

	public void setOptionalLookupTool6(IGiKbTool argObj);

	public void setOptionalLookupTool6(IGiKbProtTool argObj);

	public void setOptionalLookupTool6(IGiKbPubTool argObj);

	public IGiKbTool getOptionalLookupTool7();

	public void setOptionalLookupTool7(Short argToolId7);

	public void setOptionalLookupTool7(IGiKbTool argObj);

	public void setOptionalLookupTool7(IGiKbProtTool argObj);

	public void setOptionalLookupTool7(IGiKbPubTool argObj);

	public String getRequiredName();
	public void setRequiredName( String value );
	public String getOptionalDescr();
	public void setOptionalDescr( String value );
	public String getOptionalRevisionString();
	public void setOptionalRevisionString( String value );
	public boolean getRequiredIsSupported();
	public void setRequiredIsSupported( boolean value );
	public boolean getRequiredGenerate();
	public void setRequiredGenerate( boolean value );
	public short getRequiredToolId0();
	public void setRequiredToolId0( short value );
	public Short getOptionalToolId1();
	public void setOptionalToolId1( Short value );
	public Short getOptionalToolId2();
	public void setOptionalToolId2( Short value );
	public Short getOptionalToolId3();
	public void setOptionalToolId3( Short value );
	public Short getOptionalToolId4();
	public void setOptionalToolId4( Short value );
	public Short getOptionalToolId5();
	public void setOptionalToolId5( Short value );
	public Short getOptionalToolId6();
	public void setOptionalToolId6( Short value );
	public Short getOptionalToolId7();
	public void setOptionalToolId7( Short value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbToolSet src );

	public void setToolSet( IGiKbToolSet src );

	public void set( IGiKbToolSetH src );

	public void setToolSet( IGiKbToolSetH src );

	public void set( IGiKbProtToolSet src );

	public void setToolSet( IGiKbProtToolSet src );

	public void set( IGiKbProtToolSetH src );

	public void setToolSet( IGiKbProtToolSetH src );

	public void set( IGiKbPubToolSet src );

	public void setToolSet( IGiKbPubToolSet src );

	public void set( IGiKbPubToolSetH src );

	public void setToolSet( IGiKbPubToolSetH src );

	public String getXmlAttrFragment();

	public String toString();
}
