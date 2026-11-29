// Description: Java 25 edit object instance implementation for GiKb GelPrefixLine.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

import java.math.*;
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
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbGelPrefixLineEditObj
	extends GiKbGelInstructionEditObj

	implements IGiKbGelPrefixLineEditObj
{
	protected IGiKbGelInstructionObj optionalLookupRemainder;

	public GiKbGelPrefixLineEditObj( IGiKbGelPrefixLineObj argOrig ) {
		super( argOrig );
		optionalLookupRemainder = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGelPrefixLineTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelPrefixLine" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( super.getObjScope() );
	}

	@Override
	public String getObjName() {
		String objName;
		long val = rec.getRequiredGelInstId();
		objName = Long.toString( val );
		return( objName );
	}

	@Override
	public ICFAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				else if( qualifyingClass.isInstance( container ) ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		else {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	@Override
	public ICFAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFAnyObj subObj = null;
		ICFAnyObj retObj;
		int nextDot = objName.indexOf( '.' );
		if( nextDot >= 0 ) {
			nextName = objName.substring( 0, nextDot );
			remainingName = objName.substring( nextDot + 1 );
		}
		else {
			nextName = objName;
			remainingName = null;
		}
		if( remainingName == null ) {
			retObj = subObj;
		}
		else if( subObj == null ) {
			retObj = null;
		}
		else {
			retObj = subObj.getNamedObject( remainingName );
		}
		return( retObj );
	}

	@Override
	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				qualName = containerName + "." + qualName;
				container = container.getObjScope();
			}
		}
		return( qualName );
	}

	@Override
	public IGiKbGelInstructionObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbGelPrefixLineObj retobj = getSchema().getGelPrefixLineTableObj().realiseGelPrefixLine( (IGiKbGelPrefixLineObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGelPrefixLine().forget();
	}

	@Override
	public IGiKbGelInstructionObj create() {
		copyRecToOrig();
		IGiKbGelPrefixLineObj retobj = ((IGiKbSchemaObj)getOrigAsGelPrefixLine().getSchema()).getGelPrefixLineTableObj().createGelPrefixLine( getOrigAsGelPrefixLine() );
		if( retobj == getOrigAsGelPrefixLine() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGelInstructionEditObj update() {
		getSchema().getGelPrefixLineTableObj().updateGelPrefixLine( (IGiKbGelPrefixLineObj)this );
		return( null );
	}

	@Override
	public GiKbGelInstructionEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGelPrefixLineTableObj().deleteGelPrefixLine( getOrigAsGelPrefixLine() );
		return( null );
	}

	@Override
	public IGiKbGelPrefixLineTableObj getGelPrefixLineTable() {
		return( orig.getSchema().getGelPrefixLineTableObj() );
	}

	@Override
	public IGiKbGelPrefixLineEditObj getEditAsGelPrefixLine() {
		return( (IGiKbGelPrefixLineEditObj)this );
	}

	@Override
	public IGiKbGelPrefixLineObj getOrigAsGelPrefixLine() {
		return( (IGiKbGelPrefixLineObj)orig );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			rec = getOrigAsGelPrefixLine().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelPrefixLine().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelInstruction value ) {
		if( rec != value ) {
			super.setRec( value );
			optionalLookupRemainder = null;
		}
	}

	@Override
	public IGiKbGelPrefixLine getGelPrefixLineRec() {
		return( (IGiKbGelPrefixLine)getRec() );
	}

	@Override
	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	@Override
	public long getRequiredGelCacheId() {
		return( getPKey().getRequiredGelCacheId() );
	}

	@Override
	public long getRequiredGelInstId() {
		return( getPKey().getRequiredGelInstId() );
	}

	@Override
	public void setRequiredGelInstId(long value) {
		if ((getPKey().getRequiredGelInstId() != value ) || ( getGelInstructionRec().getRequiredGelInstId() != value )) {
			getPKey().setRequiredGelInstId(value);
			getGelInstructionRec().setRequiredGelInstId( value );
		}
	}

	@Override
	public String getRequiredPrefixName() {
		return( getGelPrefixLineRec().getRequiredPrefixName() );
	}

	@Override
	public void setRequiredPrefixName( String value ) {
		if( getGelPrefixLineRec().getRequiredPrefixName() != value ) {
			getGelPrefixLineRec().setRequiredPrefixName( value );
		}
	}

	@Override
	public Long getOptionalRemainderTenantId() {
		return( getGelPrefixLineRec().getOptionalRemainderTenantId() );
	}

	@Override
	public long getRequiredRemainderGelCacheId() {
		return( getGelPrefixLineRec().getRequiredRemainderGelCacheId() );
	}

	@Override
	public Long getOptionalRemainderInstId() {
		return( getGelPrefixLineRec().getOptionalRemainderInstId() );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupRemainder() {
		return( getOptionalLookupRemainder( false ) );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupRemainder( boolean forceRead ) {
		if( forceRead || ( optionalLookupRemainder == null ) ) {
			boolean anyMissing = false;
			if( getGelPrefixLineRec().getOptionalRemainderTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelPrefixLineRec().getOptionalRemainderInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelInstructionObj obj = ((IGiKbSchemaObj)getOrigAsGelPrefixLine().getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getGelPrefixLineRec().getOptionalRemainderTenantId(),
					getGelPrefixLineRec().getRequiredRemainderGelCacheId(),
					getGelPrefixLineRec().getOptionalRemainderInstId() );
				optionalLookupRemainder = obj;
			}
		}
		return( optionalLookupRemainder );
	}

	@Override
	public void setOptionalLookupRemainder( IGiKbGelInstructionObj value ) {
		if( rec == null ) {
			getGelPrefixLineRec();
		}
		if( value != null ) {
			optionalLookupRemainder = value;
			getGelPrefixLineRec().setOptionalLookupRemainder(value.getGelInstructionRec());
		}
		else {
			optionalLookupRemainder = null;
			getGelPrefixLineRec().setOptionalLookupRemainder((IGiKbGelInstruction)null);
		}
		optionalLookupRemainder = value;
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGelPrefixLine origRec = getOrigAsGelPrefixLine().getGelPrefixLineRec();
		IGiKbGelPrefixLine myRec = getGelPrefixLineRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGelPrefixLine origRec = getOrigAsGelPrefixLine().getGelPrefixLineRec();
		IGiKbGelPrefixLine myRec = getGelPrefixLineRec();
		myRec.set( origRec );
	}
}
