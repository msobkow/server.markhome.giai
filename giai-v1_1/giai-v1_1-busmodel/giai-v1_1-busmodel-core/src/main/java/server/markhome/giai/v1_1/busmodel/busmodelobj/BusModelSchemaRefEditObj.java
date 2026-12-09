// Description: Java 25 edit object instance implementation for BusModel SchemaRef.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

package server.markhome.giai.v1_1.busmodel.busmodelobj;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.fractal.gikbpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

public class BusModelSchemaRefEditObj
	extends BusModelScopeEditObj

	implements IBusModelSchemaRefEditObj
{
	protected IBusModelSchemaDefObj requiredContainerSchema;
	protected IBusModelSchemaDefObj optionalLookupRefSchema;
	protected IBusModelSchemaRefObj optionalLookupPrev;
	protected IBusModelSchemaRefObj optionalLookupNext;

	public BusModelSchemaRefEditObj( IBusModelSchemaRefObj argOrig ) {
		super( argOrig );
		requiredContainerSchema = null;
		optionalLookupRefSchema = null;
		optionalLookupPrev = null;
		optionalLookupNext = null;
	}

	@Override
	public int getClassCode() {
		return( ((IBusModelSchemaObj)orig.getSchema()).getSchemaRefTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "SchemaRef" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IBusModelSchemaDefObj scope = getRequiredContainerSchema();
		return( scope );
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
				if( container instanceof IBusModelClusterObj ) {
					break;
				}
				else if( container instanceof IBusModelTenantObj ) {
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
				if( container instanceof IBusModelClusterObj ) {
					break;
				}
				else if( container instanceof IBusModelTenantObj ) {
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
			if( container instanceof ISecureClusterObj ) {
				container = null;
			}
			else if( container instanceof ISecureTenantObj ) {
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
	public IBusModelScopeObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IBusModelSchemaRefObj retobj = getSchema().getSchemaRefTableObj().realiseSchemaRef( (IBusModelSchemaRefObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsSchemaRef().forget();
	}

	@Override
	public IBusModelSchemaRefObj moveUp() {
		throw new CFCannotMoveEditedObjectException( getClass(),	"moveUp" );
	}

	@Override
	public IBusModelSchemaRefObj moveDown() {
		throw new CFCannotMoveEditedObjectException( getClass(),	"moveDown" );
	}

	@Override
	public IBusModelScopeObj create() {
		copyRecToOrig();
		IBusModelSchemaRefObj retobj = ((IBusModelSchemaObj)getOrigAsSchemaRef().getSchema()).getSchemaRefTableObj().createSchemaRef( getOrigAsSchemaRef() );
		if( retobj == getOrigAsSchemaRef() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public BusModelScopeEditObj update() {
		getSchema().getSchemaRefTableObj().updateSchemaRef( (IBusModelSchemaRefObj)this );
		return( null );
	}

	@Override
	public BusModelScopeEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getSchemaRefTableObj().deleteSchemaRef( getOrigAsSchemaRef() );
		return( null );
	}

	@Override
	public IBusModelSchemaRefTableObj getSchemaRefTable() {
		return( orig.getSchema().getSchemaRefTableObj() );
	}

	@Override
	public IBusModelSchemaRefEditObj getEditAsSchemaRef() {
		return( (IBusModelSchemaRefEditObj)this );
	}

	@Override
	public IBusModelSchemaRefObj getOrigAsSchemaRef() {
		return( (IBusModelSchemaRefObj)orig );
	}

	@Override
	public IBusModelScope getRec() {
		if( rec == null ) {
			rec = getOrigAsSchemaRef().getSchema().getBusModelBackingStore().getBusModelFactory().getFactorySchemaRef().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IBusModelScope value ) {
		if( rec != value ) {
			super.setRec( value );
			requiredContainerSchema = null;
			optionalLookupRefSchema = null;
			optionalLookupPrev = null;
			optionalLookupNext = null;
		}
	}

	@Override
	public IBusModelSchemaRef getSchemaRefRec() {
		return( (IBusModelSchemaRef)getRec() );
	}

	@Override
	public ICFKeyHash384 getRequiredId() {
		return( getPKey() );
	}

	@Override
	public void setRequiredId(ICFKeyHash384 value) {
		if (getPKey() != value) {
			setPKey(value);
		}
	}

	@Override
	public ICFKeyHash384 getRequiredSchemaId() {
		return( getSchemaRefRec().getRequiredSchemaId() );
	}

	@Override
	public String getRequiredName() {
		return( getSchemaRefRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getSchemaRefRec().getRequiredName() != value ) {
			getSchemaRefRec().setRequiredName( value );
		}
	}

	@Override
	public String getRequiredRefModelName() {
		return( getSchemaRefRec().getRequiredRefModelName() );
	}

	@Override
	public void setRequiredRefModelName( String value ) {
		if( getSchemaRefRec().getRequiredRefModelName() != value ) {
			getSchemaRefRec().setRequiredRefModelName( value );
		}
	}

	@Override
	public String getRequiredIncludeRoot() {
		return( getSchemaRefRec().getRequiredIncludeRoot() );
	}

	@Override
	public void setRequiredIncludeRoot( String value ) {
		if( getSchemaRefRec().getRequiredIncludeRoot() != value ) {
			getSchemaRefRec().setRequiredIncludeRoot( value );
		}
	}

	@Override
	public ICFKeyHash384 getOptionalRefSchemaId() {
		return( getSchemaRefRec().getOptionalRefSchemaId() );
	}

	@Override
	public ICFKeyHash384 getOptionalPrevId() {
		return( getSchemaRefRec().getOptionalPrevId() );
	}

	@Override
	public ICFKeyHash384 getOptionalNextId() {
		return( getSchemaRefRec().getOptionalNextId() );
	}

	@Override
	public IBusModelSchemaDefObj getRequiredContainerSchema() {
		return( getRequiredContainerSchema( false ) );
	}

	@Override
	public IBusModelSchemaDefObj getRequiredContainerSchema( boolean forceRead ) {
		if( forceRead || ( requiredContainerSchema == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IBusModelSchemaDefObj obj = ((IBusModelSchemaObj)getOrigAsSchemaRef().getSchema()).getSchemaDefTableObj().readSchemaDefByIdIdx( getSchemaRefRec().getRequiredSchemaId() );
				requiredContainerSchema = obj;
				if( obj != null ) {
					requiredContainerSchema = obj;
				}
			}
		}
		return( requiredContainerSchema );
	}

	@Override
	public void setRequiredContainerSchema( IBusModelSchemaDefObj value ) {
		if( rec == null ) {
			getSchemaRefRec();
		}
		if( value != null ) {
			requiredContainerSchema = value;
			getSchemaRefRec().setRequiredContainerSchema(value.getSchemaDefRec());
		}
		requiredContainerSchema = value;
	}

	@Override
	public IBusModelSchemaDefObj getOptionalLookupRefSchema() {
		return( getOptionalLookupRefSchema( false ) );
	}

	@Override
	public IBusModelSchemaDefObj getOptionalLookupRefSchema( boolean forceRead ) {
		if( forceRead || ( optionalLookupRefSchema == null ) ) {
			boolean anyMissing = false;
			if( getSchemaRefRec().getOptionalRefSchemaId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelSchemaDefObj obj = ((IBusModelSchemaObj)getOrigAsSchemaRef().getSchema()).getSchemaDefTableObj().readSchemaDefByIdIdx( getSchemaRefRec().getOptionalRefSchemaId() );
				optionalLookupRefSchema = obj;
			}
		}
		return( optionalLookupRefSchema );
	}

	@Override
	public void setOptionalLookupRefSchema( IBusModelSchemaDefObj value ) {
		if( rec == null ) {
			getSchemaRefRec();
		}
		if( value != null ) {
			optionalLookupRefSchema = value;
			getSchemaRefRec().setOptionalLookupRefSchema(value.getSchemaDefRec());
		}
		else {
			optionalLookupRefSchema = null;
			getSchemaRefRec().setOptionalLookupRefSchema((IBusModelSchemaDef)null);
		}
		optionalLookupRefSchema = value;
	}

	@Override
	public IBusModelSchemaRefObj getOptionalLookupPrev() {
		return( getOptionalLookupPrev( false ) );
	}

	@Override
	public IBusModelSchemaRefObj getOptionalLookupPrev( boolean forceRead ) {
		if( forceRead || ( optionalLookupPrev == null ) ) {
			boolean anyMissing = false;
			if( getSchemaRefRec().getOptionalPrevId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelSchemaRefObj obj = ((IBusModelSchemaObj)getOrigAsSchemaRef().getSchema()).getSchemaRefTableObj().readSchemaRefByIdIdx( getSchemaRefRec().getOptionalPrevId() );
				optionalLookupPrev = obj;
			}
		}
		return( optionalLookupPrev );
	}

	@Override
	public void setOptionalLookupPrev( IBusModelSchemaRefObj value ) {
		if( rec == null ) {
			getSchemaRefRec();
		}
		if( value != null ) {
			optionalLookupPrev = value;
			getSchemaRefRec().setOptionalLookupPrev(value.getSchemaRefRec());
		}
		else {
			optionalLookupPrev = null;
			getSchemaRefRec().setOptionalLookupPrev((IBusModelSchemaRef)null);
		}
		optionalLookupPrev = value;
	}

	@Override
	public IBusModelSchemaRefObj getOptionalLookupNext() {
		return( getOptionalLookupNext( false ) );
	}

	@Override
	public IBusModelSchemaRefObj getOptionalLookupNext( boolean forceRead ) {
		if( forceRead || ( optionalLookupNext == null ) ) {
			boolean anyMissing = false;
			if( getSchemaRefRec().getOptionalNextId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelSchemaRefObj obj = ((IBusModelSchemaObj)getOrigAsSchemaRef().getSchema()).getSchemaRefTableObj().readSchemaRefByIdIdx( getSchemaRefRec().getOptionalNextId() );
				optionalLookupNext = obj;
			}
		}
		return( optionalLookupNext );
	}

	@Override
	public void setOptionalLookupNext( IBusModelSchemaRefObj value ) {
		if( rec == null ) {
			getSchemaRefRec();
		}
		if( value != null ) {
			optionalLookupNext = value;
			getSchemaRefRec().setOptionalLookupNext(value.getSchemaRefRec());
		}
		else {
			optionalLookupNext = null;
			getSchemaRefRec().setOptionalLookupNext((IBusModelSchemaRef)null);
		}
		optionalLookupNext = value;
	}

	@Override
	public void copyRecToOrig() {
		IBusModelSchemaRef origRec = getOrigAsSchemaRef().getSchemaRefRec();
		IBusModelSchemaRef myRec = getSchemaRefRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IBusModelSchemaRef origRec = getOrigAsSchemaRef().getSchemaRefRec();
		IBusModelSchemaRef myRec = getSchemaRefRec();
		myRec.set( origRec );
	}
}
