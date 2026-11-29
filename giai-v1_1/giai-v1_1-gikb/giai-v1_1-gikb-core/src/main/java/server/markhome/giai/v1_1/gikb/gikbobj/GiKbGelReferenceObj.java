// Description: Java 25 base object instance implementation for GelReference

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
import com.github.msobkow.cfcore.MssCF.*;

public class GiKbGelReferenceObj
	extends GiKbGelInstructionObj
	implements IGiKbGelReferenceObj
{
	protected IGiKbGelInstructionObj optionalLookupRemainder;

	public GiKbGelReferenceObj() {
		super();
		optionalLookupRemainder = null;
	}

	public GiKbGelReferenceObj( IGiKbSchemaObj argSchema ) {
		super( argSchema );
		optionalLookupRemainder = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getGelReferenceTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelReference" );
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
		IGiKbGelReferenceObj retobj = ((IGiKbSchemaObj)getSchema()).getGelReferenceTableObj().realiseGelReference(
			(IGiKbGelReferenceObj)this );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getGelReferenceTableObj().reallyDeepDisposeGelReference( (IGiKbGelReferenceObj)this );
	}

	@Override
	public IGiKbGelInstructionObj read() {
		IGiKbGelReferenceObj retobj = ((IGiKbSchemaObj)getSchema()).getGelReferenceTableObj().readGelReferenceByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), false );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelInstructionObj read( boolean forceRead ) {
		IGiKbGelReferenceObj retobj = ((IGiKbSchemaObj)getSchema()).getGelReferenceTableObj().readGelReferenceByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), forceRead );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelReferenceTableObj getGelReferenceTable() {
		return( ((IGiKbSchemaObj)getSchema()).getGelReferenceTableObj() );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelReference().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableGelReference().readDerivedByPIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey().getRequiredTenantId(),
						getPKey().getRequiredGelCacheId(),
						getPKey().getRequiredGelInstId() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelInstruction value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbGelReference ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbGelReferenceRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredContainerGelCache = null;
		optionalLookupChainInst = null;
		optionalLookupRemainder = null;
	}

	@Override
	public IGiKbGelReference getGelReferenceRec() {
		return( (IGiKbGelReference)getRec() );
	}

	@Override
	public IGiKbGelInstructionEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbGelReferenceObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbGelReferenceObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getGelReferenceTableObj().lockGelReference( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getGelReferenceTableObj().newEditInstance( lockobj );
		return( (IGiKbGelInstructionEditObj)edit );
	}

	@Override
	public IGiKbGelReferenceEditObj getEditAsGelReference() {
		return( (IGiKbGelReferenceEditObj)edit );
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
	public IGiKbGelInstructionObj getOptionalLookupRemainder() {
		return( getOptionalLookupRemainder( false ) );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupRemainder( boolean forceRead ) {
		if( ( optionalLookupRemainder == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGelReferenceRec().getOptionalRemainderTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelReferenceRec().getOptionalRemainderInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupRemainder = ((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getGelReferenceRec().getOptionalRemainderTenantId(),
					getGelReferenceRec().getRequiredRemainderGelCacheId(),
					getGelReferenceRec().getOptionalRemainderInstId(), forceRead );
			}
		}
		return( optionalLookupRemainder );
	}

	@Override
	public String getRequiredReferenceName() {
		return( getGelReferenceRec().getRequiredReferenceName() );
	}

	@Override
	public Long getOptionalRemainderTenantId() {
		return( getGelReferenceRec().getOptionalRemainderTenantId() );
	}

	@Override
	public long getRequiredRemainderGelCacheId() {
		return( getGelReferenceRec().getRequiredRemainderGelCacheId() );
	}

	@Override
	public Long getOptionalRemainderInstId() {
		return( getGelReferenceRec().getOptionalRemainderInstId() );
	}

	public String expand( MssCFGenContext genContext ) {
		String retval;
		final String S_ProcName = "GiKbGelReference.expand() ";
		String referenceName = getRequiredReferenceName();

		String generatingBuild = genContext.getGeneratingBuild();

		IGiKbGenItemObj genItem = genContext.getGenEngine().findContextItem(genContext, referenceName );
		if( genItem == null ) {
			genContext.getGenEngine().getLog().message( "Could not resolve reference method \""
				+ referenceName
				+ "\". \""
				+ "$" + getRequiredSourceText() + "$"
				+ "\" is invalid" );
			return( null );
		}

		if( ! ( genItem instanceof MssCFGenReferenceObj ) ) {
			genContext.getGenEngine().getLog().message( "Resolution of reference method \""
				+ referenceName
				+ "\" returned a "
				+ genItem.getClass().getPackage().getName() + "." + genItem.getClass().getSimpleName()
				+ ", not a MssCFGenReferenceObj. \""
				+ "$" + getRequiredSourceText() + "$"
				+ "\" is invalid" );
			return( null );
		}

		MssCFGenReferenceObj reference = (MssCFGenReferenceObj)genItem;

		ICFLibAnyObj refDef = reference.dereference( genContext );
		if( refDef == null ) {
			genContext.getGenEngine().getLog().message( "Resolution of reference \""
				+ referenceName
				+ "\" returned null. \""
				+ "$" + getRequiredSourceText() + "$"
				+ "\" is invalid" );
			return( null );
		}

		MssCFGenContext refContext = genContext.buildRefContext( generatingBuild, refDef );
		if( refContext == null ) {
			throw new RuntimeException( S_ProcName +  "buildRefContext() failed" );
		}

		IGiKbGelInstructionObj remainder = getOptionalLookupRemainder();

		String expansion;
		if( remainder == null ) {
			expansion = "";
		}
		else {
			expansion = remainder.expand( refContext );
		}

		return( expansion );
	}
}
