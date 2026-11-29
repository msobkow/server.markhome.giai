// Description: Java 25 base object instance implementation for ToolSet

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

public class GiKbToolSetObj
	implements IGiKbToolSetObj
{
	protected boolean isNew;
	protected IGiKbToolSetEditObj edit;
	protected IGiKbSchemaObj schema;
	protected $implCommaIJavaOptAtomType$ pKey;
	protected IGiKbToolSet rec;
	protected IGiKbToolObj requiredLookupTool0;
	protected IGiKbToolObj optionalLookupTool1;
	protected IGiKbToolObj optionalLookupTool2;
	protected IGiKbToolObj optionalLookupTool3;
	protected IGiKbToolObj optionalLookupTool4;
	protected IGiKbToolObj optionalLookupTool5;
	protected IGiKbToolObj optionalLookupTool6;
	protected IGiKbToolObj optionalLookupTool7;

	public GiKbToolSetObj() {
		isNew = true;
		requiredLookupTool0 = null;
		optionalLookupTool1 = null;
		optionalLookupTool2 = null;
		optionalLookupTool3 = null;
		optionalLookupTool4 = null;
		optionalLookupTool5 = null;
		optionalLookupTool6 = null;
		optionalLookupTool7 = null;
	}

	public GiKbToolSetObj( IGiKbSchemaObj argSchema ) {
		schema = argSchema;
		isNew = true;
		edit = null;
		requiredLookupTool0 = null;
		optionalLookupTool1 = null;
		optionalLookupTool2 = null;
		optionalLookupTool3 = null;
		optionalLookupTool4 = null;
		optionalLookupTool5 = null;
		optionalLookupTool6 = null;
		optionalLookupTool7 = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getToolSetTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "ToolSet" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( null );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredName();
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
	public IGiKbToolSetObj realise() {
		IGiKbToolSetObj retobj = ((IGiKbSchemaObj)getSchema()).getToolSetTableObj().realiseToolSet(
			(IGiKbToolSetObj)this );
		return( (IGiKbToolSetObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getToolSetTableObj().reallyDeepDisposeToolSet( (IGiKbToolSetObj)this );
	}

	@Override
	public IGiKbToolSetObj read() {
		IGiKbToolSetObj retobj = ((IGiKbSchemaObj)getSchema()).getToolSetTableObj().readToolSetByIdIdx( getPKey(), false );
		return( (IGiKbToolSetObj)retobj );
	}

	@Override
	public IGiKbToolSetObj read( boolean forceRead ) {
		IGiKbToolSetObj retobj = ((IGiKbSchemaObj)getSchema()).getToolSetTableObj().readToolSetByIdIdx( getPKey(), forceRead );
		return( (IGiKbToolSetObj)retobj );
	}

	@Override
	public IGiKbToolSetTableObj getToolSetTable() {
		return( ((IGiKbSchemaObj)getSchema()).getToolSetTableObj() );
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
	public IGiKbToolSet getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableToolSet().readDerivedByIdIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbToolSet value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbToolSet ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbToolSetRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredLookupTool0 = null;
		optionalLookupTool1 = null;
		optionalLookupTool2 = null;
		optionalLookupTool3 = null;
		optionalLookupTool4 = null;
		optionalLookupTool5 = null;
		optionalLookupTool6 = null;
		optionalLookupTool7 = null;
	}

	@Override
	public IGiKbToolSet getToolSetRec() {
		return( (IGiKbToolSet)getRec() );
	}

	@Override
	public $implCommaIJavaOptAtomType$ getPKey() {
		return( pKey );
	}

	@Override
	public void setPKey( $implCommaIJavaOptAtomType$ value ) {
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
	public IGiKbToolSetEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbToolSetObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbToolSetObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getToolSetTableObj().lockToolSet( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getToolSetTableObj().newEditInstance( lockobj );
		return( (IGiKbToolSetEditObj)edit );
	}

	@Override
	public void endEdit() {
		edit = null;
	}

	@Override
	public IGiKbToolSetEditObj getEdit() {
		return( edit );
	}

	@Override
	public IGiKbToolSetEditObj getEditAsToolSet() {
		return( (IGiKbToolSetEditObj)edit );
	}

	@Override
	public short getRequiredId() {
		return( getPKey() );
	}

	@Override
	public IGiKbToolObj getRequiredLookupTool0() {
		return( getRequiredLookupTool0( false ) );
	}

	@Override
	public IGiKbToolObj getRequiredLookupTool0( boolean forceRead ) {
		if( ( requiredLookupTool0 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredLookupTool0 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getRequiredToolId0(), forceRead );
			}
		}
		return( requiredLookupTool0 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool1() {
		return( getOptionalLookupTool1( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool1( boolean forceRead ) {
		if( ( optionalLookupTool1 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId1() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool1 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId1(), forceRead );
			}
		}
		return( optionalLookupTool1 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool2() {
		return( getOptionalLookupTool2( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool2( boolean forceRead ) {
		if( ( optionalLookupTool2 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId2() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool2 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId2(), forceRead );
			}
		}
		return( optionalLookupTool2 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool3() {
		return( getOptionalLookupTool3( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool3( boolean forceRead ) {
		if( ( optionalLookupTool3 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId3() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool3 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId3(), forceRead );
			}
		}
		return( optionalLookupTool3 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool4() {
		return( getOptionalLookupTool4( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool4( boolean forceRead ) {
		if( ( optionalLookupTool4 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId4() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool4 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId4(), forceRead );
			}
		}
		return( optionalLookupTool4 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool5() {
		return( getOptionalLookupTool5( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool5( boolean forceRead ) {
		if( ( optionalLookupTool5 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId5() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool5 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId5(), forceRead );
			}
		}
		return( optionalLookupTool5 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool6() {
		return( getOptionalLookupTool6( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool6( boolean forceRead ) {
		if( ( optionalLookupTool6 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId6() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool6 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId6(), forceRead );
			}
		}
		return( optionalLookupTool6 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool7() {
		return( getOptionalLookupTool7( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool7( boolean forceRead ) {
		if( ( optionalLookupTool7 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId7() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool7 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId7(), forceRead );
			}
		}
		return( optionalLookupTool7 );
	}

	@Override
	public String getRequiredName() {
		return( getToolSetRec().getRequiredName() );
	}

	@Override
	public String getOptionalDescr() {
		return( getToolSetRec().getOptionalDescr() );
	}

	@Override
	public String getOptionalRevisionString() {
		return( getToolSetRec().getOptionalRevisionString() );
	}

	@Override
	public boolean getRequiredIsSupported() {
		return( getToolSetRec().getRequiredIsSupported() );
	}

	@Override
	public boolean getRequiredGenerate() {
		return( getToolSetRec().getRequiredGenerate() );
	}

	@Override
	public short getRequiredToolId0() {
		return( getToolSetRec().getRequiredToolId0() );
	}

	@Override
	public Short getOptionalToolId1() {
		return( getToolSetRec().getOptionalToolId1() );
	}

	@Override
	public Short getOptionalToolId2() {
		return( getToolSetRec().getOptionalToolId2() );
	}

	@Override
	public Short getOptionalToolId3() {
		return( getToolSetRec().getOptionalToolId3() );
	}

	@Override
	public Short getOptionalToolId4() {
		return( getToolSetRec().getOptionalToolId4() );
	}

	@Override
	public Short getOptionalToolId5() {
		return( getToolSetRec().getOptionalToolId5() );
	}

	@Override
	public Short getOptionalToolId6() {
		return( getToolSetRec().getOptionalToolId6() );
	}

	@Override
	public Short getOptionalToolId7() {
		return( getToolSetRec().getOptionalToolId7() );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				rec.setPKey(getPKey());
			}
		}
		if( edit != null ) {
			edit.copyPKeyToRec();
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				setPKey(rec.getPKey());
			}
		}
	}
}
