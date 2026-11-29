// Description: Java 25 base object instance implementation for GelSwitchLimb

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

public class GiKbGelSwitchLimbObj
	implements IGiKbGelSwitchLimbObj
{
	protected boolean isNew;
	protected IGiKbGelSwitchLimbEditObj edit;
	protected IGiKbSchemaObj schema;
	protected IGiKbGelSwitchLimbPKey pKey;
	protected IGiKbGelSwitchLimb rec;
	protected IGiKbGelSwitchObj requiredParentSwitch;
	protected IGiKbTenantObj requiredOwnerTenant;

	public GiKbGelSwitchLimbObj() {
		isNew = true;
		requiredParentSwitch = null;
		requiredOwnerTenant = null;
	}

	public GiKbGelSwitchLimbObj( IGiKbSchemaObj argSchema ) {
		schema = argSchema;
		isNew = true;
		edit = null;
		requiredParentSwitch = null;
		requiredOwnerTenant = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getGelSwitchLimbTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelSwitchLimb" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( null );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredLimbName();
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
	public IGiKbGelSwitchLimbObj realise() {
		IGiKbGelSwitchLimbObj retobj = ((IGiKbSchemaObj)getSchema()).getGelSwitchLimbTableObj().realiseGelSwitchLimb(
			(IGiKbGelSwitchLimbObj)this );
		return( (IGiKbGelSwitchLimbObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getGelSwitchLimbTableObj().reallyDeepDisposeGelSwitchLimb( (IGiKbGelSwitchLimbObj)this );
	}

	@Override
	public IGiKbGelSwitchLimbObj read() {
		IGiKbGelSwitchLimbObj retobj = ((IGiKbSchemaObj)getSchema()).getGelSwitchLimbTableObj().readGelSwitchLimbByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(),
			getPKey().getRequiredLimbName(), false );
		return( (IGiKbGelSwitchLimbObj)retobj );
	}

	@Override
	public IGiKbGelSwitchLimbObj read( boolean forceRead ) {
		IGiKbGelSwitchLimbObj retobj = ((IGiKbSchemaObj)getSchema()).getGelSwitchLimbTableObj().readGelSwitchLimbByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(),
			getPKey().getRequiredLimbName(), forceRead );
		return( (IGiKbGelSwitchLimbObj)retobj );
	}

	@Override
	public IGiKbGelSwitchLimbTableObj getGelSwitchLimbTable() {
		return( ((IGiKbSchemaObj)getSchema()).getGelSwitchLimbTableObj() );
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = value;
	}

	@Override
	public IGiKbGelSwitchLimb getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableGelSwitchLimb().readDerivedByPIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey().getRequiredTenantId(),
						getPKey().getRequiredGelCacheId(),
						getPKey().getRequiredGelInstId(),
						getPKey().getRequiredLimbName() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelSwitchLimb value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbGelSwitchLimb ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbGelSwitchLimbRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredParentSwitch = null;
		requiredOwnerTenant = null;
	}

	@Override
	public IGiKbGelSwitchLimb getGelSwitchLimbRec() {
		return( (IGiKbGelSwitchLimb)getRec() );
	}

	@Override
	public IGiKbGelSwitchLimbPKey getPKey() {
		if( pKey == null ) {
			pKey = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitchLimb().newPKey();
		}
		return( pKey );
	}

	@Override
	public void setPKey( IGiKbGelSwitchLimbPKey value ) {
		if( pKey != value ) {
			pKey = value;
			copyPKeyToRec();
		}
	}

	@Override
	public boolean getIsNew() {
		return( isNew );
	}

	@Override
	public void setIsNew( boolean value ) {
		isNew = value;
	}

	@Override
	public IGiKbGelSwitchLimbEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbGelSwitchLimbObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbGelSwitchLimbObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getGelSwitchLimbTableObj().lockGelSwitchLimb( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getGelSwitchLimbTableObj().newEditInstance( lockobj );
		return( (IGiKbGelSwitchLimbEditObj)edit );
	}

	@Override
	public void endEdit() {
		edit = null;
	}

	@Override
	public IGiKbGelSwitchLimbEditObj getEdit() {
		return( edit );
	}

	@Override
	public IGiKbGelSwitchLimbEditObj getEditAsGelSwitchLimb() {
		return( (IGiKbGelSwitchLimbEditObj)edit );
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
	public String getRequiredLimbName() {
		return( getPKey().getRequiredLimbName() );
	}

	@Override
	public IGiKbGelSwitchObj getRequiredParentSwitch() {
		return( getRequiredParentSwitch( false ) );
	}

	@Override
	public IGiKbGelSwitchObj getRequiredParentSwitch( boolean forceRead ) {
		if( ( requiredParentSwitch == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredParentSwitch = ((IGiKbSchemaObj)getSchema()).getGelSwitchTableObj().readGelSwitchByPIdx( getPKey().getRequiredTenantId(),
					getPKey().getRequiredGelCacheId(),
					getPKey().getRequiredGelInstId(), forceRead );
			}
		}
		return( requiredParentSwitch );
	}

	@Override
	public IGiKbTenantObj getRequiredOwnerTenant() {
		return( getRequiredOwnerTenant( false ) );
	}

	@Override
	public IGiKbTenantObj getRequiredOwnerTenant( boolean forceRead ) {
		if( ( requiredOwnerTenant == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredOwnerTenant = ((IGiKbSchemaObj)getSchema()).getTenantTableObj().readTenantByIdIdx( getPKey().getRequiredTenantId(), forceRead );
			}
		}
		return( requiredOwnerTenant );
	}

	@Override
	public String getRequiredLimbExpansion() {
		return( getGelSwitchLimbRec().getRequiredLimbExpansion() );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredTenantId(getPKey().getRequiredTenantId());
			rec.getPKey().setRequiredGelCacheId(getPKey().getRequiredGelCacheId());
			rec.getPKey().setRequiredGelInstId(getPKey().getRequiredGelInstId());
			rec.getPKey().setRequiredLimbName(getPKey().getRequiredLimbName());
		}
		if( edit != null ) {
			edit.copyPKeyToRec();
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredTenantId(rec.getPKey().getRequiredTenantId());
			getPKey().setRequiredGelCacheId(rec.getPKey().getRequiredGelCacheId());
			getPKey().setRequiredGelInstId(rec.getPKey().getRequiredGelInstId());
			getPKey().setRequiredLimbName(rec.getPKey().getRequiredLimbName());
		}
	}
}
