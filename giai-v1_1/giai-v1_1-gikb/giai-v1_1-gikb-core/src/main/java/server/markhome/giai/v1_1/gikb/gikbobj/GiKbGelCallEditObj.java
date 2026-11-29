// Description: Java 25 edit object instance implementation for GiKb GelCall.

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

public class GiKbGelCallEditObj
	extends GiKbGelInstructionEditObj

	implements IGiKbGelCallEditObj
{
	protected IGiKbGelSequenceObj optionalParentSeqInst;
	protected IGiKbGelInstructionObj optionalLookupCallInst;
	protected IGiKbGelCallObj optionalLookupPrevInst;
	protected IGiKbGelCallObj optionalLookupNextInst;

	public GiKbGelCallEditObj( IGiKbGelCallObj argOrig ) {
		super( argOrig );
		optionalParentSeqInst = null;
		optionalLookupCallInst = null;
		optionalLookupPrevInst = null;
		optionalLookupNextInst = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGelCallTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelCall" );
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
		IGiKbGelCallObj retobj = getSchema().getGelCallTableObj().realiseGelCall( (IGiKbGelCallObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGelCall().forget();
	}

	@Override
	public IGiKbGelInstructionObj create() {
		copyRecToOrig();
		IGiKbGelCallObj retobj = ((IGiKbSchemaObj)getOrigAsGelCall().getSchema()).getGelCallTableObj().createGelCall( getOrigAsGelCall() );
		if( retobj == getOrigAsGelCall() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGelInstructionEditObj update() {
		getSchema().getGelCallTableObj().updateGelCall( (IGiKbGelCallObj)this );
		return( null );
	}

	@Override
	public GiKbGelInstructionEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGelCallTableObj().deleteGelCall( getOrigAsGelCall() );
		return( null );
	}

	@Override
	public IGiKbGelCallTableObj getGelCallTable() {
		return( orig.getSchema().getGelCallTableObj() );
	}

	@Override
	public IGiKbGelCallEditObj getEditAsGelCall() {
		return( (IGiKbGelCallEditObj)this );
	}

	@Override
	public IGiKbGelCallObj getOrigAsGelCall() {
		return( (IGiKbGelCallObj)orig );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			rec = getOrigAsGelCall().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelInstruction value ) {
		if( rec != value ) {
			super.setRec( value );
			optionalParentSeqInst = null;
			optionalLookupCallInst = null;
			optionalLookupPrevInst = null;
			optionalLookupNextInst = null;
		}
	}

	@Override
	public IGiKbGelCall getGelCallRec() {
		return( (IGiKbGelCall)getRec() );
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
	public Long getOptionalSeqInstTenantId() {
		return( getGelCallRec().getOptionalSeqInstTenantId() );
	}

	@Override
	public Long getOptionalSeqInstGelCacheId() {
		return( getGelCallRec().getOptionalSeqInstGelCacheId() );
	}

	@Override
	public Long getOptionalSeqInstId() {
		return( getGelCallRec().getOptionalSeqInstId() );
	}

	@Override
	public Long getOptionalCallInstTenantId() {
		return( getGelCallRec().getOptionalCallInstTenantId() );
	}

	@Override
	public Long getOptionalCallInstGelCacheId() {
		return( getGelCallRec().getOptionalCallInstGelCacheId() );
	}

	@Override
	public Long getOptionalCallInstId() {
		return( getGelCallRec().getOptionalCallInstId() );
	}

	@Override
	public Long getOptionalPrevInstTenantId() {
		return( getGelCallRec().getOptionalPrevInstTenantId() );
	}

	@Override
	public Long getOptionalPrevInstGelCacheId() {
		return( getGelCallRec().getOptionalPrevInstGelCacheId() );
	}

	@Override
	public Long getOptionalPrevInstGelInstId() {
		return( getGelCallRec().getOptionalPrevInstGelInstId() );
	}

	@Override
	public Long getOptionalNextInstTenantId() {
		return( getGelCallRec().getOptionalNextInstTenantId() );
	}

	@Override
	public Long getOptionalNextInstGelCacheId() {
		return( getGelCallRec().getOptionalNextInstGelCacheId() );
	}

	@Override
	public Long getOptionalNextInstGelInstId() {
		return( getGelCallRec().getOptionalNextInstGelInstId() );
	}

	@Override
	public IGiKbGelSequenceObj getOptionalParentSeqInst() {
		return( getOptionalParentSeqInst( false ) );
	}

	@Override
	public IGiKbGelSequenceObj getOptionalParentSeqInst( boolean forceRead ) {
		if( forceRead || ( optionalParentSeqInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallRec().getOptionalSeqInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalSeqInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalSeqInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelSequenceObj obj = ((IGiKbSchemaObj)getOrigAsGelCall().getSchema()).getGelSequenceTableObj().readGelSequenceByPIdx( getGelCallRec().getOptionalSeqInstTenantId(),
					getGelCallRec().getOptionalSeqInstGelCacheId(),
					getGelCallRec().getOptionalSeqInstId() );
				optionalParentSeqInst = obj;
			}
		}
		return( optionalParentSeqInst );
	}

	@Override
	public void setOptionalParentSeqInst( IGiKbGelSequenceObj value ) {
		if( rec == null ) {
			getGelCallRec();
		}
		if( value != null ) {
			optionalParentSeqInst = value;
			getGelCallRec().setOptionalParentSeqInst(value.getGelSequenceRec());
		}
		else {
			optionalParentSeqInst = null;
			getGelCallRec().setOptionalParentSeqInst((IGiKbGelSequence)null);
		}
		optionalParentSeqInst = value;
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupCallInst() {
		return( getOptionalLookupCallInst( false ) );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupCallInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupCallInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallRec().getOptionalCallInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalCallInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalCallInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelInstructionObj obj = ((IGiKbSchemaObj)getOrigAsGelCall().getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getGelCallRec().getOptionalCallInstTenantId(),
					getGelCallRec().getOptionalCallInstGelCacheId(),
					getGelCallRec().getOptionalCallInstId() );
				optionalLookupCallInst = obj;
			}
		}
		return( optionalLookupCallInst );
	}

	@Override
	public void setOptionalLookupCallInst( IGiKbGelInstructionObj value ) {
		if( rec == null ) {
			getGelCallRec();
		}
		if( value != null ) {
			optionalLookupCallInst = value;
			getGelCallRec().setOptionalLookupCallInst(value.getGelInstructionRec());
		}
		else {
			optionalLookupCallInst = null;
			getGelCallRec().setOptionalLookupCallInst((IGiKbGelInstruction)null);
		}
		optionalLookupCallInst = value;
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupPrevInst() {
		return( getOptionalLookupPrevInst( false ) );
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupPrevInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupPrevInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallRec().getOptionalPrevInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalPrevInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalPrevInstGelInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelCallObj obj = ((IGiKbSchemaObj)getOrigAsGelCall().getSchema()).getGelCallTableObj().readGelCallByPIdx( getGelCallRec().getOptionalPrevInstTenantId(),
					getGelCallRec().getOptionalPrevInstGelCacheId(),
					getGelCallRec().getOptionalPrevInstGelInstId() );
				optionalLookupPrevInst = obj;
			}
		}
		return( optionalLookupPrevInst );
	}

	@Override
	public void setOptionalLookupPrevInst( IGiKbGelCallObj value ) {
		if( rec == null ) {
			getGelCallRec();
		}
		if( value != null ) {
			optionalLookupPrevInst = value;
			getGelCallRec().setOptionalLookupPrevInst(value.getGelCallRec());
		}
		else {
			optionalLookupPrevInst = null;
			getGelCallRec().setOptionalLookupPrevInst((IGiKbGelCall)null);
		}
		optionalLookupPrevInst = value;
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupNextInst() {
		return( getOptionalLookupNextInst( false ) );
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupNextInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupNextInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallRec().getOptionalNextInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalNextInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalNextInstGelInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelCallObj obj = ((IGiKbSchemaObj)getOrigAsGelCall().getSchema()).getGelCallTableObj().readGelCallByPIdx( getGelCallRec().getOptionalNextInstTenantId(),
					getGelCallRec().getOptionalNextInstGelCacheId(),
					getGelCallRec().getOptionalNextInstGelInstId() );
				optionalLookupNextInst = obj;
			}
		}
		return( optionalLookupNextInst );
	}

	@Override
	public void setOptionalLookupNextInst( IGiKbGelCallObj value ) {
		if( rec == null ) {
			getGelCallRec();
		}
		if( value != null ) {
			optionalLookupNextInst = value;
			getGelCallRec().setOptionalLookupNextInst(value.getGelCallRec());
		}
		else {
			optionalLookupNextInst = null;
			getGelCallRec().setOptionalLookupNextInst((IGiKbGelCall)null);
		}
		optionalLookupNextInst = value;
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGelCall origRec = getOrigAsGelCall().getGelCallRec();
		IGiKbGelCall myRec = getGelCallRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGelCall origRec = getOrigAsGelCall().getGelCallRec();
		IGiKbGelCall myRec = getGelCallRec();
		myRec.set( origRec );
	}
}
