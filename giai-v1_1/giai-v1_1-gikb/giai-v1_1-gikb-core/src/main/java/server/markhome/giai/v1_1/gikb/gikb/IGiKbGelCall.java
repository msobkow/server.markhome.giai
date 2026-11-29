// Description: Java 25 interface for a GelCall record declementation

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
 *	IGiKbGelCall persistence instances have CodeVis Public, meaning that any user interface or referencing schema can access it.
 */
public interface IGiKbGelCall
	extends IGiKbGelInstruction
{
	public static final long SEQINSTTENANTID_MIN_VALUE = 0L;
	public static final long SEQINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long SEQINSTID_MIN_VALUE = 0L;
	public static final long CALLINSTTENANTID_MIN_VALUE = 0L;
	public static final long CALLINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long CALLINSTID_MIN_VALUE = 0L;
	public static final long PREVINSTTENANTID_MIN_VALUE = 0L;
	public static final long PREVINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long PREVINSTGELINSTID_MIN_VALUE = 0L;
	public static final long NEXTINSTTENANTID_MIN_VALUE = 0L;
	public static final long NEXTINSTGELCACHEID_MIN_VALUE = 0L;
	public static final long NEXTINSTGELINSTID_MIN_VALUE = 0L;
	public static final long SEQINSTTENANTID_INIT_VALUE = 0L;
	public static final long SEQINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long SEQINSTID_INIT_VALUE = 0L;
	public static final long CALLINSTTENANTID_INIT_VALUE = 0L;
	public static final long CALLINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long CALLINSTID_INIT_VALUE = 0L;
	public static final long PREVINSTTENANTID_INIT_VALUE = 0L;
	public static final long PREVINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long PREVINSTGELINSTID_INIT_VALUE = 0L;
	public static final long NEXTINSTTENANTID_INIT_VALUE = 0L;
	public static final long NEXTINSTGELCACHEID_INIT_VALUE = 0L;
	public static final long NEXTINSTGELINSTID_INIT_VALUE = 0L;
	public final static int CLASS_CODE = 0xa91c;
	public final static String S_CLASS_CODE = "a91c";

	public IGiKbGelSequence getOptionalParentSeqInst();

	public void setOptionalParentSeqInst(Long argSeqInstTenantId,
		Long argSeqInstGelCacheId,
		Long argSeqInstId);

	public void setOptionalParentSeqInst(IGiKbGelSequence argObj);

	public void setOptionalParentSeqInst(IGiKbProtGelSequence argObj);

	public void setOptionalParentSeqInst(IGiKbPubGelSequence argObj);

	public IGiKbGelInstruction getOptionalLookupCallInst();

	public void setOptionalLookupCallInst(Long argCallInstTenantId,
		Long argCallInstGelCacheId,
		Long argCallInstId);

	public void setOptionalLookupCallInst(IGiKbGelInstruction argObj);

	public void setOptionalLookupCallInst(IGiKbProtGelInstruction argObj);

	public void setOptionalLookupCallInst(IGiKbPubGelInstruction argObj);

	public IGiKbGelCall getOptionalLookupPrevInst();

	public void setOptionalLookupPrevInst(Long argPrevInstTenantId,
		Long argPrevInstGelCacheId,
		Long argPrevInstGelInstId);

	public void setOptionalLookupPrevInst(IGiKbGelCall argObj);

	public void setOptionalLookupPrevInst(IGiKbProtGelCall argObj);

	public void setOptionalLookupPrevInst(IGiKbPubGelCall argObj);

	public IGiKbGelCall getOptionalLookupNextInst();

	public void setOptionalLookupNextInst(Long argNextInstTenantId,
		Long argNextInstGelCacheId,
		Long argNextInstGelInstId);

	public void setOptionalLookupNextInst(IGiKbGelCall argObj);

	public void setOptionalLookupNextInst(IGiKbProtGelCall argObj);

	public void setOptionalLookupNextInst(IGiKbPubGelCall argObj);

	public Long getOptionalSeqInstTenantId();
	public void setOptionalSeqInstTenantId( Long value );
	public Long getOptionalSeqInstGelCacheId();
	public void setOptionalSeqInstGelCacheId( Long value );
	public Long getOptionalSeqInstId();
	public void setOptionalSeqInstId( Long value );
	public Long getOptionalCallInstTenantId();
	public void setOptionalCallInstTenantId( Long value );
	public Long getOptionalCallInstGelCacheId();
	public void setOptionalCallInstGelCacheId( Long value );
	public Long getOptionalCallInstId();
	public void setOptionalCallInstId( Long value );
	public Long getOptionalPrevInstTenantId();
	public void setOptionalPrevInstTenantId( Long value );
	public Long getOptionalPrevInstGelCacheId();
	public void setOptionalPrevInstGelCacheId( Long value );
	public Long getOptionalPrevInstGelInstId();
	public void setOptionalPrevInstGelInstId( Long value );
	public Long getOptionalNextInstTenantId();
	public void setOptionalNextInstTenantId( Long value );
	public Long getOptionalNextInstGelCacheId();
	public void setOptionalNextInstGelCacheId( Long value );
	public Long getOptionalNextInstGelInstId();
	public void setOptionalNextInstGelInstId( Long value );
	public boolean equals( Object obj );

	public int hashCode();

	public int compareTo( Object obj );

	public void set( IGiKbGelInstruction src );

	public void setGelCall( IGiKbGelCall src );

	public void set( IGiKbGelInstructionH src );

	public void setGelCall( IGiKbGelCallH src );

	public void set( IGiKbProtGelInstruction src );

	public void setGelCall( IGiKbProtGelCall src );

	public void set( IGiKbProtGelInstructionH src );

	public void setGelCall( IGiKbProtGelCallH src );

	public void set( IGiKbPubGelInstruction src );

	public void setGelCall( IGiKbPubGelCall src );

	public void set( IGiKbPubGelInstructionH src );

	public void setGelCall( IGiKbPubGelCallH src );

	public String getXmlAttrFragment();

	public String toString();
}
