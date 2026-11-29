// Description: Java 25 edit object instance implementation for GiKb GelSequence.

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

public class GiKbGelSequenceEditObj
	extends GiKbGelInstructionEditObj

	implements IGiKbGelSequenceEditObj
{
	protected List<IGiKbGelCallObj> optionalChildrenCalls;
	protected IGiKbGelCallObj optionalLookupFirstInst;
	protected IGiKbGelCallObj optionalLookupLastInst;

	public GiKbGelSequenceEditObj( IGiKbGelSequenceObj argOrig ) {
		super( argOrig );
		optionalLookupFirstInst = null;
		optionalLookupLastInst = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGelSequenceTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelSequence" );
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
		IGiKbGelSequenceObj retobj = getSchema().getGelSequenceTableObj().realiseGelSequence( (IGiKbGelSequenceObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGelSequence().forget();
	}

	@Override
	public IGiKbGelInstructionObj create() {
		copyRecToOrig();
		IGiKbGelSequenceObj retobj = ((IGiKbSchemaObj)getOrigAsGelSequence().getSchema()).getGelSequenceTableObj().createGelSequence( getOrigAsGelSequence() );
		if( retobj == getOrigAsGelSequence() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGelInstructionEditObj update() {
		getSchema().getGelSequenceTableObj().updateGelSequence( (IGiKbGelSequenceObj)this );
		return( null );
	}

	@Override
	public GiKbGelInstructionEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGelSequenceTableObj().deleteGelSequence( getOrigAsGelSequence() );
		return( null );
	}

	@Override
	public IGiKbGelSequenceTableObj getGelSequenceTable() {
		return( orig.getSchema().getGelSequenceTableObj() );
	}

	@Override
	public IGiKbGelSequenceEditObj getEditAsGelSequence() {
		return( (IGiKbGelSequenceEditObj)this );
	}

	@Override
	public IGiKbGelSequenceObj getOrigAsGelSequence() {
		return( (IGiKbGelSequenceObj)orig );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			rec = getOrigAsGelSequence().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelInstruction value ) {
		if( rec != value ) {
			super.setRec( value );
			optionalLookupFirstInst = null;
			optionalLookupLastInst = null;
		}
	}

	@Override
	public IGiKbGelSequence getGelSequenceRec() {
		return( (IGiKbGelSequence)getRec() );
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
	public Long getOptionalFirstInstTenantId() {
		return( getGelSequenceRec().getOptionalFirstInstTenantId() );
	}

	@Override
	public Long getOptionalFirstInstGelCacheId() {
		return( getGelSequenceRec().getOptionalFirstInstGelCacheId() );
	}

	@Override
	public Long getOptionalFirstInstId() {
		return( getGelSequenceRec().getOptionalFirstInstId() );
	}

	@Override
	public Long getOptionalLastInstTenantId() {
		return( getGelSequenceRec().getOptionalLastInstTenantId() );
	}

	@Override
	public Long getOptionalLastInstGelCacheId() {
		return( getGelSequenceRec().getOptionalLastInstGelCacheId() );
	}

	@Override
	public Long getOptionalLastInstId() {
		return( getGelSequenceRec().getOptionalLastInstId() );
	}

	@Override
	public List<IGiKbGelCallObj> getOptionalChildrenCalls() {
		List<IGiKbGelCallObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getGelCallTableObj().readGelCallBySeqIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbGelCallObj> getOptionalChildrenCalls( boolean forceRead ) {
		List<IGiKbGelCallObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getGelCallTableObj().readGelCallBySeqIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(),
			forceRead );
		return( retval );
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupFirstInst() {
		return( getOptionalLookupFirstInst( false ) );
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupFirstInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupFirstInst == null ) ) {
			boolean anyMissing = false;
			if( getGelSequenceRec().getOptionalFirstInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelSequenceRec().getOptionalFirstInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelSequenceRec().getOptionalFirstInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelCallObj obj = ((IGiKbSchemaObj)getOrigAsGelSequence().getSchema()).getGelCallTableObj().readGelCallByPIdx( getGelSequenceRec().getOptionalFirstInstTenantId(),
					getGelSequenceRec().getOptionalFirstInstGelCacheId(),
					getGelSequenceRec().getOptionalFirstInstId() );
				optionalLookupFirstInst = obj;
			}
		}
		return( optionalLookupFirstInst );
	}

	@Override
	public void setOptionalLookupFirstInst( IGiKbGelCallObj value ) {
		if( rec == null ) {
			getGelSequenceRec();
		}
		if( value != null ) {
			optionalLookupFirstInst = value;
			getGelSequenceRec().setOptionalLookupFirstInst(value.getGelCallRec());
		}
		else {
			optionalLookupFirstInst = null;
			getGelSequenceRec().setOptionalLookupFirstInst((IGiKbGelCall)null);
		}
		optionalLookupFirstInst = value;
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupLastInst() {
		return( getOptionalLookupLastInst( false ) );
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupLastInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupLastInst == null ) ) {
			boolean anyMissing = false;
			if( getGelSequenceRec().getOptionalLastInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelSequenceRec().getOptionalLastInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelSequenceRec().getOptionalLastInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelCallObj obj = ((IGiKbSchemaObj)getOrigAsGelSequence().getSchema()).getGelCallTableObj().readGelCallByPIdx( getGelSequenceRec().getOptionalLastInstTenantId(),
					getGelSequenceRec().getOptionalLastInstGelCacheId(),
					getGelSequenceRec().getOptionalLastInstId() );
				optionalLookupLastInst = obj;
			}
		}
		return( optionalLookupLastInst );
	}

	@Override
	public void setOptionalLookupLastInst( IGiKbGelCallObj value ) {
		if( rec == null ) {
			getGelSequenceRec();
		}
		if( value != null ) {
			optionalLookupLastInst = value;
			getGelSequenceRec().setOptionalLookupLastInst(value.getGelCallRec());
		}
		else {
			optionalLookupLastInst = null;
			getGelSequenceRec().setOptionalLookupLastInst((IGiKbGelCall)null);
		}
		optionalLookupLastInst = value;
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGelSequence origRec = getOrigAsGelSequence().getGelSequenceRec();
		IGiKbGelSequence myRec = getGelSequenceRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGelSequence origRec = getOrigAsGelSequence().getGelSequenceRec();
		IGiKbGelSequence myRec = getGelSequenceRec();
		myRec.set( origRec );
	}
}
