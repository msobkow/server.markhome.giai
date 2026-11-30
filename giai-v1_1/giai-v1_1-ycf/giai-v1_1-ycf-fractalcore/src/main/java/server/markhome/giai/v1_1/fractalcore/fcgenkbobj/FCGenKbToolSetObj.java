/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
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
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.fcgenkbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;

public class CFGenKbToolSetObj
	implements ICFGenKbToolSetObj
{
	public final static String CLASS_CODE = "a928";
	protected boolean isNew;
	protected ICFGenKbToolSetEditObj edit;
	protected ICFGenKbSchemaObj schema;
	protected CFGenKbToolSetPKey pKey;
	protected CFGenKbToolSetBuff buff;
	protected ICFGenKbToolObj requiredLookupTool0;
	protected ICFGenKbToolObj optionalLookupTool1;
	protected ICFGenKbToolObj optionalLookupTool2;
	protected ICFGenKbToolObj optionalLookupTool3;
	protected ICFGenKbToolObj optionalLookupTool4;
	protected ICFGenKbToolObj optionalLookupTool5;
	protected ICFGenKbToolObj optionalLookupTool6;
	protected ICFGenKbToolObj optionalLookupTool7;

	public CFGenKbToolSetObj() {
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

	public CFGenKbToolSetObj( ICFGenKbSchemaObj argSchema ) {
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

	public String getClassCode() {
		return( CLASS_CODE );
	}

	public String getGenDefName() {
		return( "ToolSet" );
	}

	public ICFLibAnyObj getScope() {
		return( null );
	}

	public ICFLibAnyObj getObjScope() {
		return( null );
	}

	public String getObjName() {
		String objName;
		objName = getRequiredName();
		return( objName );
	}

	public ICFLibAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFLibAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof ICFGenKbClusterObj ) {
					break;
				}
				else if( container instanceof ICFGenKbTenantObj ) {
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
				if( container instanceof ICFGenKbClusterObj ) {
					break;
				}
				else if( container instanceof ICFGenKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	public ICFLibAnyObj getNamedObject( Class qualifyingClass, String objName ) {
		ICFLibAnyObj topContainer = getObjQualifier( qualifyingClass );
		if( topContainer == null ) {
			return( null );
		}
		ICFLibAnyObj namedObject = topContainer.getNamedObject( objName );
		return( namedObject );
	}

	public ICFLibAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFLibAnyObj subObj = null;
		ICFLibAnyObj retObj;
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

	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFLibAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof ICFGenKbClusterObj ) {
				container = null;
			}
			else if( container instanceof ICFGenKbTenantObj ) {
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

	public String getObjFullName() {
		String fullName = getObjName();
		ICFLibAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof ICFGenKbClusterObj ) {
				container = null;
			}
			else if( container instanceof ICFGenKbTenantObj ) {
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

	public ICFGenKbToolSetObj realise() {
		ICFGenKbToolSetObj retobj = ((ICFGenKbSchemaObj)schema).getToolSetTableObj().realiseToolSet(
			(ICFGenKbToolSetObj)this );
		return( (ICFGenKbToolSetObj)retobj );
	}

	public void forget() {
		((ICFGenKbSchemaObj)schema).getToolSetTableObj().reallyDeepDisposeToolSet( (ICFGenKbToolSetObj)this );
	}

	public ICFGenKbToolSetObj read() {
		ICFGenKbToolSetObj retobj = ((ICFGenKbSchemaObj)schema).getToolSetTableObj().readToolSetByIdIdx( getPKey().getRequiredId(), false );
		return( (ICFGenKbToolSetObj)retobj );
	}

	public ICFGenKbToolSetObj read( boolean forceRead ) {
		ICFGenKbToolSetObj retobj = ((ICFGenKbSchemaObj)schema).getToolSetTableObj().readToolSetByIdIdx( getPKey().getRequiredId(), forceRead );
		return( (ICFGenKbToolSetObj)retobj );
	}

	public ICFGenKbToolSetTableObj getToolSetTable() {
		return( ((ICFGenKbSchemaObj)schema).getToolSetTableObj() );
	}

	public ICFGenKbSchemaObj getSchema() {
		return( schema );
	}

	public void setSchema( ICFGenKbSchemaObj value ) {
		schema = value;
	}

	public CFGenKbToolSetBuff getBuff() {
		if( buff == null ) {
			if( isNew ) {
				buff = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryToolSet().newBuff();
			}
			else {
				// Read the data buff via the backing store
				buff = ((ICFGenKbSchema)schema.getBackingStore()).getTableToolSet().readDerivedByIdIdx( ((ICFGenKbSchemaObj)schema).getAuthorization(),
						getPKey().getRequiredId() );
				if( buff != null ) {
					copyBuffToPKey();
				}
			}
		}
		return( buff );
	}

	public void setBuff( CFGenKbToolSetBuff value ) {
		if( ! ( ( value == null ) || ( value instanceof CFGenKbToolSetBuff ) ) ) {
			throw new CFLibUnsupportedClassException( getClass(),
				"setBuff",
				"value",
				value,
				"CFGenKbToolSetBuff" );
		}
		buff = value;
		copyBuffToPKey();
		requiredLookupTool0 = null;
		optionalLookupTool1 = null;
		optionalLookupTool2 = null;
		optionalLookupTool3 = null;
		optionalLookupTool4 = null;
		optionalLookupTool5 = null;
		optionalLookupTool6 = null;
		optionalLookupTool7 = null;
	}

	public CFGenKbToolSetBuff getToolSetBuff() {
		return( (CFGenKbToolSetBuff)getBuff() );
	}

	public CFGenKbToolSetPKey getPKey() {
		if( pKey == null ) {
			pKey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryToolSet().newPKey();
		}
		return( pKey );
	}

	public void setPKey( CFGenKbToolSetPKey value ) {
		if( pKey != value ) {
			pKey = value;
			copyPKeyToBuff();
		}
	}

	public boolean getIsNew() {
		return( isNew );
	}

	public void setIsNew( boolean value ) {
		isNew = value;
	}

	public ICFGenKbToolSetEditObj beginEdit() {
		if( edit != null ) {
			throw new CFLibUsageException( getClass(), "beginEdit", "An edit is already open" );
		}
		ICFGenKbToolSetObj lockobj;
		if( getIsNew() ) {
			lockobj = (ICFGenKbToolSetObj)this;
		}
		else {
			lockobj = ((ICFGenKbSchemaObj)schema).getToolSetTableObj().lockToolSet( getPKey() );
		}
		edit = ((ICFGenKbSchemaObj)schema).getToolSetTableObj().newEditInstance( lockobj );
		return( (ICFGenKbToolSetEditObj)edit );
	}

	public void endEdit() {
		edit = null;
	}

	public ICFGenKbToolSetEditObj getEdit() {
		return( edit );
	}

	public ICFGenKbToolSetEditObj getEditAsToolSet() {
		return( (ICFGenKbToolSetEditObj)edit );
	}

	public short getRequiredId() {
		return( getPKey().getRequiredId() );
	}

	public String getRequiredName() {
		return( getToolSetBuff().getRequiredName() );
	}

	public String getOptionalDescr() {
		return( getToolSetBuff().getOptionalDescr() );
	}

	public String getOptionalRevisionString() {
		return( getToolSetBuff().getOptionalRevisionString() );
	}

	public boolean getRequiredIsSupported() {
		return( getToolSetBuff().getRequiredIsSupported() );
	}

	public boolean getRequiredGenerate() {
		return( getToolSetBuff().getRequiredGenerate() );
	}

	public short getRequiredToolId0() {
		return( getToolSetBuff().getRequiredToolId0() );
	}

	public Short getOptionalToolId1() {
		return( getToolSetBuff().getOptionalToolId1() );
	}

	public Short getOptionalToolId2() {
		return( getToolSetBuff().getOptionalToolId2() );
	}

	public Short getOptionalToolId3() {
		return( getToolSetBuff().getOptionalToolId3() );
	}

	public Short getOptionalToolId4() {
		return( getToolSetBuff().getOptionalToolId4() );
	}

	public Short getOptionalToolId5() {
		return( getToolSetBuff().getOptionalToolId5() );
	}

	public Short getOptionalToolId6() {
		return( getToolSetBuff().getOptionalToolId6() );
	}

	public Short getOptionalToolId7() {
		return( getToolSetBuff().getOptionalToolId7() );
	}

	public ICFGenKbToolObj getRequiredLookupTool0() {
		return( getRequiredLookupTool0( false ) );
	}

	public ICFGenKbToolObj getRequiredLookupTool0( boolean forceRead ) {
		if( ( requiredLookupTool0 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredLookupTool0 = ((ICFGenKbSchemaObj)schema).getToolTableObj().readToolByIdIdx( getToolSetBuff().getRequiredToolId0(), forceRead );
			}
		}
		return( requiredLookupTool0 );
	}

	public ICFGenKbToolObj getOptionalLookupTool1() {
		return( getOptionalLookupTool1( false ) );
	}

	public ICFGenKbToolObj getOptionalLookupTool1( boolean forceRead ) {
		if( ( optionalLookupTool1 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetBuff().getOptionalToolId1() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool1 = ((ICFGenKbSchemaObj)schema).getToolTableObj().readToolByIdIdx( getToolSetBuff().getOptionalToolId1(), forceRead );
			}
		}
		return( optionalLookupTool1 );
	}

	public ICFGenKbToolObj getOptionalLookupTool2() {
		return( getOptionalLookupTool2( false ) );
	}

	public ICFGenKbToolObj getOptionalLookupTool2( boolean forceRead ) {
		if( ( optionalLookupTool2 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetBuff().getOptionalToolId2() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool2 = ((ICFGenKbSchemaObj)schema).getToolTableObj().readToolByIdIdx( getToolSetBuff().getOptionalToolId2(), forceRead );
			}
		}
		return( optionalLookupTool2 );
	}

	public ICFGenKbToolObj getOptionalLookupTool3() {
		return( getOptionalLookupTool3( false ) );
	}

	public ICFGenKbToolObj getOptionalLookupTool3( boolean forceRead ) {
		if( ( optionalLookupTool3 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetBuff().getOptionalToolId3() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool3 = ((ICFGenKbSchemaObj)schema).getToolTableObj().readToolByIdIdx( getToolSetBuff().getOptionalToolId3(), forceRead );
			}
		}
		return( optionalLookupTool3 );
	}

	public ICFGenKbToolObj getOptionalLookupTool4() {
		return( getOptionalLookupTool4( false ) );
	}

	public ICFGenKbToolObj getOptionalLookupTool4( boolean forceRead ) {
		if( ( optionalLookupTool4 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetBuff().getOptionalToolId4() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool4 = ((ICFGenKbSchemaObj)schema).getToolTableObj().readToolByIdIdx( getToolSetBuff().getOptionalToolId4(), forceRead );
			}
		}
		return( optionalLookupTool4 );
	}

	public ICFGenKbToolObj getOptionalLookupTool5() {
		return( getOptionalLookupTool5( false ) );
	}

	public ICFGenKbToolObj getOptionalLookupTool5( boolean forceRead ) {
		if( ( optionalLookupTool5 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetBuff().getOptionalToolId5() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool5 = ((ICFGenKbSchemaObj)schema).getToolTableObj().readToolByIdIdx( getToolSetBuff().getOptionalToolId5(), forceRead );
			}
		}
		return( optionalLookupTool5 );
	}

	public ICFGenKbToolObj getOptionalLookupTool6() {
		return( getOptionalLookupTool6( false ) );
	}

	public ICFGenKbToolObj getOptionalLookupTool6( boolean forceRead ) {
		if( ( optionalLookupTool6 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetBuff().getOptionalToolId6() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool6 = ((ICFGenKbSchemaObj)schema).getToolTableObj().readToolByIdIdx( getToolSetBuff().getOptionalToolId6(), forceRead );
			}
		}
		return( optionalLookupTool6 );
	}

	public ICFGenKbToolObj getOptionalLookupTool7() {
		return( getOptionalLookupTool7( false ) );
	}

	public ICFGenKbToolObj getOptionalLookupTool7( boolean forceRead ) {
		if( ( optionalLookupTool7 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetBuff().getOptionalToolId7() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool7 = ((ICFGenKbSchemaObj)schema).getToolTableObj().readToolByIdIdx( getToolSetBuff().getOptionalToolId7(), forceRead );
			}
		}
		return( optionalLookupTool7 );
	}

	public void copyPKeyToBuff() {
		if( buff != null ) {
			buff.setRequiredId( getPKey().getRequiredId() );
		}
		if( edit != null ) {
			edit.copyPKeyToBuff();
		}
	}

	public void copyBuffToPKey() {
		getPKey().setRequiredId( buff.getRequiredId() );
	}
}fcgenkbobj;
