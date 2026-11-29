// Description: Java 25 edit object instance implementation for GiKb GelInstruction.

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
import com.github.msobkow.cfcore.MssCF.MssCFEngine;
import com.github.msobkow.cfcore.MssCF.MssCFGenContext;

public class GiKbGelInstructionEditObj
	implements IGiKbGelInstructionEditObj
{
	protected IGiKbGelInstructionObj orig;
	protected IGiKbGelInstruction rec;
	protected IGiKbTenantObj requiredOwnerTenant;
	protected IGiKbGelCacheObj requiredContainerGelCache;
	protected IGiKbGelInstructionObj optionalLookupChainInst;

	public GiKbGelInstructionEditObj( IGiKbGelInstructionObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbGelInstruction origRec = orig.getRec();
		rec.set( origRec );
		requiredOwnerTenant = null;
		requiredContainerGelCache = null;
		optionalLookupChainInst = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGelInstructionTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelInstruction" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbGelCacheObj scope = getRequiredContainerGelCache();
		return( scope );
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
	public ICFAnyObj getNamedObject( Class qualifyingClass, String objName ) {
		ICFAnyObj topContainer = getObjQualifier( qualifyingClass );
		if( topContainer == null ) {
			return( null );
		}
		ICFAnyObj namedObject = topContainer.getNamedObject( objName );
		return( namedObject );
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
	public String getObjFullName() {
		String fullName = getObjName();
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
				fullName = containerName + "." + fullName;
				container = container.getObjScope();
			}
		}
		return( fullName );
	}

	@Override
	public IGiKbGelInstructionObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbGelInstructionObj retobj = getSchema().getGelInstructionTableObj().realiseGelInstruction( (IGiKbGelInstructionObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGelInstruction().forget();
	}

	@Override
	public IGiKbGelInstructionObj read() {
		IGiKbGelInstructionObj retval = getOrigAsGelInstruction().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbGelInstructionObj read( boolean forceRead ) {
		IGiKbGelInstructionObj retval = getOrigAsGelInstruction().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbGelInstructionObj create() {
		copyRecToOrig();
		IGiKbGelInstructionObj retobj = ((IGiKbSchemaObj)getOrigAsGelInstruction().getSchema()).getGelInstructionTableObj().createGelInstruction( getOrigAsGelInstruction() );
		if( retobj == getOrigAsGelInstruction() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGelInstructionEditObj update() {
		getSchema().getGelInstructionTableObj().updateGelInstruction( (IGiKbGelInstructionObj)this );
		return( null );
	}

	@Override
	public GiKbGelInstructionEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGelInstructionTableObj().deleteGelInstruction( getOrigAsGelInstruction() );
		return( null );
	}

	@Override
	public IGiKbGelInstructionTableObj getGelInstructionTable() {
		return( orig.getSchema().getGelInstructionTableObj() );
	}

	@Override
	public IGiKbGelInstructionEditObj getEdit() {
		return( (IGiKbGelInstructionEditObj)this );
	}

	@Override
	public IGiKbGelInstructionEditObj getEditAsGelInstruction() {
		return( (IGiKbGelInstructionEditObj)this );
	}

	@Override
	public IGiKbGelInstructionEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbGelInstructionObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbGelInstructionObj getOrigAsGelInstruction() {
		return( (IGiKbGelInstructionObj)orig );
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( orig.getSchema() );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		orig.setSchema(value);
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			rec = getOrigAsGelInstruction().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelInstruction value ) {
		if( rec != value ) {
			rec = value;
			requiredOwnerTenant = null;
			requiredContainerGelCache = null;
			optionalLookupChainInst = null;
		}
	}

	@Override
	public IGiKbGelInstruction getGelInstructionRec() {
		return( (IGiKbGelInstruction)getRec() );
	}

	@Override
	public IGiKbGelInstructionPKey getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( IGiKbGelInstructionPKey value ) {
		orig.setPKey( value );
		copyPKeyToRec();
	}

	@Override
	public boolean getIsNew() {
		return( orig.getIsNew() );
	}

	@Override
	public void setIsNew( boolean value ) {
		orig.setIsNew( value );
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
	public Long getOptionalChainInstTenantId() {
		return( getGelInstructionRec().getOptionalChainInstTenantId() );
	}

	@Override
	public Long getOptionalChainInstGelCacheId() {
		return( getGelInstructionRec().getOptionalChainInstGelCacheId() );
	}

	@Override
	public Long getOptionalChainInstGelInstId() {
		return( getGelInstructionRec().getOptionalChainInstGelInstId() );
	}

	@Override
	public String getRequiredSourceText() {
		return( getGelInstructionRec().getRequiredSourceText() );
	}

	@Override
	public void setRequiredSourceText( String value ) {
		if( getGelInstructionRec().getRequiredSourceText() != value ) {
			getGelInstructionRec().setRequiredSourceText( value );
		}
	}

	@Override
	public IGiKbTenantObj getRequiredOwnerTenant() {
		return( getRequiredOwnerTenant( false ) );
	}

	@Override
	public IGiKbTenantObj getRequiredOwnerTenant( boolean forceRead ) {
		if( forceRead || ( requiredOwnerTenant == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbTenantObj obj = ((IGiKbSchemaObj)getOrigAsGelInstruction().getSchema()).getTenantTableObj().readTenantByIdIdx( getPKey().getRequiredTenantId() );
				requiredOwnerTenant = obj;
			}
		}
		return( requiredOwnerTenant );
	}

	@Override
	public void setRequiredOwnerTenant( IGiKbTenantObj value ) {
		if( rec == null ) {
			getGelInstructionRec();
		}
		if( value != null ) {
			requiredOwnerTenant = value;
			getGelInstructionRec().setRequiredOwnerTenant(value.getTenantRec());
		}
		requiredOwnerTenant = value;
	}

	@Override
	public IGiKbGelCacheObj getRequiredContainerGelCache() {
		return( getRequiredContainerGelCache( false ) );
	}

	@Override
	public IGiKbGelCacheObj getRequiredContainerGelCache( boolean forceRead ) {
		if( forceRead || ( requiredContainerGelCache == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbGelCacheObj obj = ((IGiKbSchemaObj)getOrigAsGelInstruction().getSchema()).getGelCacheTableObj().readGelCacheByIdIdx( getPKey().getRequiredTenantId(),
					getPKey().getRequiredGelCacheId() );
				requiredContainerGelCache = obj;
				if( obj != null ) {
					requiredContainerGelCache = obj;
				}
			}
		}
		return( requiredContainerGelCache );
	}

	@Override
	public void setRequiredContainerGelCache( IGiKbGelCacheObj value ) {
		if( rec == null ) {
			getGelInstructionRec();
		}
		if( value != null ) {
			requiredContainerGelCache = value;
			getGelInstructionRec().setRequiredContainerGelCache(value.getGelCacheRec());
		}
		requiredContainerGelCache = value;
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupChainInst() {
		return( getOptionalLookupChainInst( false ) );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupChainInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupChainInst == null ) ) {
			boolean anyMissing = false;
			if( getGelInstructionRec().getOptionalChainInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelInstructionRec().getOptionalChainInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelInstructionRec().getOptionalChainInstGelInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelInstructionObj obj = ((IGiKbSchemaObj)getOrigAsGelInstruction().getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getGelInstructionRec().getOptionalChainInstTenantId(),
					getGelInstructionRec().getOptionalChainInstGelCacheId(),
					getGelInstructionRec().getOptionalChainInstGelInstId() );
				optionalLookupChainInst = obj;
			}
		}
		return( optionalLookupChainInst );
	}

	@Override
	public void setOptionalLookupChainInst( IGiKbGelInstructionObj value ) {
		if( rec == null ) {
			getGelInstructionRec();
		}
		if( value != null ) {
			optionalLookupChainInst = value;
			getGelInstructionRec().setOptionalLookupChainInst(value.getGelInstructionRec());
		}
		else {
			optionalLookupChainInst = null;
			getGelInstructionRec().setOptionalLookupChainInst((IGiKbGelInstruction)null);
		}
		optionalLookupChainInst = value;
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredTenantId(getPKey().getRequiredTenantId());
			rec.getPKey().setRequiredGelCacheId(getPKey().getRequiredGelCacheId());
			rec.getPKey().setRequiredGelInstId(getPKey().getRequiredGelInstId());
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredTenantId(rec.getPKey().getRequiredTenantId());
			getPKey().setRequiredGelCacheId(rec.getPKey().getRequiredGelCacheId());
			getPKey().setRequiredGelInstId(rec.getPKey().getRequiredGelInstId());
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGelInstruction origRec = getOrigAsGelInstruction().getGelInstructionRec();
		IGiKbGelInstruction myRec = getGelInstructionRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGelInstruction origRec = getOrigAsGelInstruction().getGelInstructionRec();
		IGiKbGelInstruction myRec = getGelInstructionRec();
		myRec.set( origRec );
	}

	public void linkChainInstruction( IGiKbGelInstructionObj calledInstruction ) {
		throw new RuntimeException( "GiKbGelInstructionEditObj.linkChainInstruction() You are not allowed to link an instruction during edits" );
	}

	public void addCalledInstruction( IGiKbGelCacheObj gelCache, IGiKbGelInstructionObj calledInstruction ) {
		throw new RuntimeException( "GiKbGelInstructionEditObj.linkChainInstruction() You are not allowed to add an instruction during edits" );
	}

	public String expand( MssCFGenContext genContext ) {
		throw new RuntimeException( "GiKbGelInstructionEditObj.expand() You are not allowed to expand an object while it is being edited" );
	}
}
