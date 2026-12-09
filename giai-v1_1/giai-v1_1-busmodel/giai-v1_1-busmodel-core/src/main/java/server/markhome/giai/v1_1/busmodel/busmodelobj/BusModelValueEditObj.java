// Description: Java 25 edit object instance implementation for BusModel Value.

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

public class BusModelValueEditObj
	implements IBusModelValueEditObj
{
	protected IBusModelValueObj orig;
	protected IBusModelValue rec;
	protected ISecureSecUserObj createdBy = null;
	protected ISecureSecUserObj updatedBy = null;
	protected IBusModelScopeObj requiredContainerScope;
	protected IBusModelSchemaDefObj optionalLookupDefSchema;
	protected List<IBusModelTableColObj> optionalChildrenRefTableCol;
	protected List<IBusModelIndexColObj> optionalChildrenRefIndexCol;
	protected IBusModelValueObj optionalLookupPrev;
	protected IBusModelValueObj optionalLookupNext;

	public BusModelValueEditObj( IBusModelValueObj argOrig ) {
		orig = argOrig;
		getRec();
		IBusModelValue origRec = orig.getRec();
		rec.set( origRec );
		requiredContainerScope = null;
		optionalLookupDefSchema = null;
		optionalLookupPrev = null;
		optionalLookupNext = null;
	}

	@Override
	public ISecureSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IBusModelValue rec = getRec();
			createdBy = ((IBusModelSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getCreatedByUserId() );
		}
		return( createdBy );
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( getRec().getCreatedAt() );
	}

	@Override
	public ISecureSecUserObj getUpdatedBy() {
		if( updatedBy == null ) {
			IBusModelValue rec = getRec();
			updatedBy = ((IBusModelSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getUpdatedByUserId() );
		}
		return( updatedBy );
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( getRec().getUpdatedAt() );
	}

	@Override
	public void setCreatedBy( ISecureSecUserObj value ) {
		createdBy = value;
		if( value != null ) {
			getRec().setCreatedByUserId( value.getRequiredSecUserId() );
		}
	}

	@Override
	public void setCreatedAt( LocalDateTime value ) {
		getRec().setCreatedAt( value );
	}

	@Override
	public void setUpdatedBy( ISecureSecUserObj value ) {
		updatedBy = value;
		if( value != null ) {
			getRec().setUpdatedByUserId( value.getRequiredSecUserId() );
		}
	}

	@Override
	public void setUpdatedAt( LocalDateTime value ) {
		getRec().setUpdatedAt( value );
	}

	@Override
	public int getClassCode() {
		return( ((IBusModelSchemaObj)orig.getSchema()).getValueTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "Value" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IBusModelScopeObj scope = getRequiredContainerScope();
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
			if( container instanceof ISecureClusterObj ) {
				container = null;
			}
			else if( container instanceof ISecureTenantObj ) {
				container = null;
			}
			else if( container instanceof IBusModelSchemaDefObj ) {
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
			if( container instanceof ISecureClusterObj ) {
				container = null;
			}
			else if( container instanceof ISecureTenantObj ) {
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
	public IBusModelValueObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IBusModelValueObj retobj = getSchema().getValueTableObj().realiseValue( (IBusModelValueObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsValue().forget();
	}

	@Override
	public IBusModelValueObj read() {
		IBusModelValueObj retval = getOrigAsValue().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IBusModelValueObj read( boolean forceRead ) {
		IBusModelValueObj retval = getOrigAsValue().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IBusModelValueObj moveUp() {
		throw new CFCannotMoveEditedObjectException( getClass(),	"moveUp" );
	}

	@Override
	public IBusModelValueObj moveDown() {
		throw new CFCannotMoveEditedObjectException( getClass(),	"moveDown" );
	}

	@Override
	public IBusModelValueObj create() {
		copyRecToOrig();
		IBusModelValueObj retobj = ((IBusModelSchemaObj)getOrigAsValue().getSchema()).getValueTableObj().createValue( getOrigAsValue() );
		if( retobj == getOrigAsValue() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public BusModelValueEditObj update() {
		getSchema().getValueTableObj().updateValue( (IBusModelValueObj)this );
		return( null );
	}

	@Override
	public BusModelValueEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getValueTableObj().deleteValue( getOrigAsValue() );
		return( null );
	}

	@Override
	public IBusModelValueTableObj getValueTable() {
		return( orig.getSchema().getValueTableObj() );
	}

	@Override
	public IBusModelValueEditObj getEdit() {
		return( (IBusModelValueEditObj)this );
	}

	@Override
	public IBusModelValueEditObj getEditAsValue() {
		return( (IBusModelValueEditObj)this );
	}

	@Override
	public IBusModelValueEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IBusModelValueObj getOrig() {
		return( orig );
	}

	@Override
	public IBusModelValueObj getOrigAsValue() {
		return( (IBusModelValueObj)orig );
	}

	@Override
	public IBusModelSchemaObj getSchema() {
		return( orig.getSchema() );
	}

	@Override
	public void setSchema( IBusModelSchemaObj value ) {
		orig.setSchema(value);
	}

	@Override
	public IBusModelValue getRec() {
		if( rec == null ) {
			rec = getOrigAsValue().getSchema().getBusModelBackingStore().getBusModelFactory().getFactoryValue().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IBusModelValue value ) {
		if( rec != value ) {
			rec = value;
			requiredContainerScope = null;
			optionalLookupDefSchema = null;
			optionalLookupPrev = null;
			optionalLookupNext = null;
		}
	}

	@Override
	public IBusModelValue getValueRec() {
		return( (IBusModelValue)getRec() );
	}

	@Override
	public $implCommaIJavaOptAtomType$ getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( $implCommaIJavaOptAtomType$ value ) {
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
	public ICFKeyHash384 getRequiredId() {
		return( getPKey() );
	}

	@Override
	public void setRequiredId(ICFKeyHash384 value) {
		if (getPKey() != value) {
			setPKey(value);
			requiredContainerScope = null;
			optionalLookupDefSchema = null;
			optionalChildrenRefTableCol = null;
			optionalChildrenRefIndexCol = null;
			optionalLookupPrev = null;
			optionalLookupNext = null;
		}
	}

	@Override
	public ICFKeyHash384 getRequiredScopeId() {
		return( getValueRec().getRequiredScopeId() );
	}

	@Override
	public ICFKeyHash384 getOptionalDefSchemaId() {
		return( getValueRec().getOptionalDefSchemaId() );
	}

	@Override
	public String getRequiredName() {
		return( getValueRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getValueRec().getRequiredName() != value ) {
			getValueRec().setRequiredName( value );
		}
	}

	@Override
	public String getOptionalShortName() {
		return( getValueRec().getOptionalShortName() );
	}

	@Override
	public void setOptionalShortName( String value ) {
		if( getValueRec().getOptionalShortName() != value ) {
			getValueRec().setOptionalShortName( value );
		}
	}

	@Override
	public String getOptionalLabel() {
		return( getValueRec().getOptionalLabel() );
	}

	@Override
	public void setOptionalLabel( String value ) {
		if( getValueRec().getOptionalLabel() != value ) {
			getValueRec().setOptionalLabel( value );
		}
	}

	@Override
	public String getOptionalShortDescription() {
		return( getValueRec().getOptionalShortDescription() );
	}

	@Override
	public void setOptionalShortDescription( String value ) {
		if( getValueRec().getOptionalShortDescription() != value ) {
			getValueRec().setOptionalShortDescription( value );
		}
	}

	@Override
	public String getOptionalDescription() {
		return( getValueRec().getOptionalDescription() );
	}

	@Override
	public void setOptionalDescription( String value ) {
		if( getValueRec().getOptionalDescription() != value ) {
			getValueRec().setOptionalDescription( value );
		}
	}

	@Override
	public String getOptionalDefaultXmlValue() {
		return( getValueRec().getOptionalDefaultXmlValue() );
	}

	@Override
	public void setOptionalDefaultXmlValue( String value ) {
		if( getValueRec().getOptionalDefaultXmlValue() != value ) {
			getValueRec().setOptionalDefaultXmlValue( value );
		}
	}

	@Override
	public boolean getRequiredIsNullable() {
		return( getValueRec().getRequiredIsNullable() );
	}

	@Override
	public void setRequiredIsNullable( boolean value ) {
		if( getValueRec().getRequiredIsNullable() != value ) {
			getValueRec().setRequiredIsNullable( value );
		}
	}

	@Override
	public Boolean getOptionalGenerateId() {
		return( getValueRec().getOptionalGenerateId() );
	}

	@Override
	public void setOptionalGenerateId( Boolean value ) {
		if( getValueRec().getOptionalGenerateId() != value ) {
			getValueRec().setOptionalGenerateId( value );
		}
	}

	@Override
	public boolean getRequiredImplementsPolymorph() {
		return( getValueRec().getRequiredImplementsPolymorph() );
	}

	@Override
	public void setRequiredImplementsPolymorph( boolean value ) {
		if( getValueRec().getRequiredImplementsPolymorph() != value ) {
			getValueRec().setRequiredImplementsPolymorph( value );
		}
	}

	@Override
	public ICFKeyHash384 getOptionalPrevId() {
		return( getValueRec().getOptionalPrevId() );
	}

	@Override
	public ICFKeyHash384 getOptionalNextId() {
		return( getValueRec().getOptionalNextId() );
	}

	@Override
	public IBusModelScopeObj getRequiredContainerScope() {
		return( getRequiredContainerScope( false ) );
	}

	@Override
	public IBusModelScopeObj getRequiredContainerScope( boolean forceRead ) {
		if( forceRead || ( requiredContainerScope == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IBusModelScopeObj obj = ((IBusModelSchemaObj)getOrigAsValue().getSchema()).getScopeTableObj().readScopeByIdIdx( getValueRec().getRequiredScopeId() );
				requiredContainerScope = obj;
				if( obj != null ) {
					requiredContainerScope = obj;
				}
			}
		}
		return( requiredContainerScope );
	}

	@Override
	public void setRequiredContainerScope( IBusModelScopeObj value ) {
		if( rec == null ) {
			getValueRec();
		}
		if( value != null ) {
			requiredContainerScope = value;
			getValueRec().setRequiredContainerScope(value.getScopeRec());
		}
		requiredContainerScope = value;
	}

	@Override
	public IBusModelSchemaDefObj getOptionalLookupDefSchema() {
		return( getOptionalLookupDefSchema( false ) );
	}

	@Override
	public IBusModelSchemaDefObj getOptionalLookupDefSchema( boolean forceRead ) {
		if( forceRead || ( optionalLookupDefSchema == null ) ) {
			boolean anyMissing = false;
			if( getValueRec().getOptionalDefSchemaId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelSchemaDefObj obj = ((IBusModelSchemaObj)getOrigAsValue().getSchema()).getSchemaDefTableObj().readSchemaDefByIdIdx( getValueRec().getOptionalDefSchemaId() );
				optionalLookupDefSchema = obj;
			}
		}
		return( optionalLookupDefSchema );
	}

	@Override
	public void setOptionalLookupDefSchema( IBusModelSchemaDefObj value ) {
		if( rec == null ) {
			getValueRec();
		}
		if( value != null ) {
			optionalLookupDefSchema = value;
			getValueRec().setOptionalLookupDefSchema(value.getSchemaDefRec());
		}
		else {
			optionalLookupDefSchema = null;
			getValueRec().setOptionalLookupDefSchema((IBusModelSchemaDef)null);
		}
		optionalLookupDefSchema = value;
	}

	@Override
	public List<IBusModelTableColObj> getOptionalChildrenRefTableCol() {
		List<IBusModelTableColObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getTableColTableObj().readTableColByDataIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelTableColObj> getOptionalChildrenRefTableCol( boolean forceRead ) {
		List<IBusModelTableColObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getTableColTableObj().readTableColByDataIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IBusModelIndexColObj> getOptionalChildrenRefIndexCol() {
		List<IBusModelIndexColObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getIndexColTableObj().readIndexColByColIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelIndexColObj> getOptionalChildrenRefIndexCol( boolean forceRead ) {
		List<IBusModelIndexColObj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getIndexColTableObj().readIndexColByColIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public IBusModelValueObj getOptionalLookupPrev() {
		return( getOptionalLookupPrev( false ) );
	}

	@Override
	public IBusModelValueObj getOptionalLookupPrev( boolean forceRead ) {
		if( forceRead || ( optionalLookupPrev == null ) ) {
			boolean anyMissing = false;
			if( getValueRec().getOptionalPrevId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelValueObj obj = ((IBusModelSchemaObj)getOrigAsValue().getSchema()).getValueTableObj().readValueByIdIdx( getValueRec().getOptionalPrevId() );
				optionalLookupPrev = obj;
			}
		}
		return( optionalLookupPrev );
	}

	@Override
	public void setOptionalLookupPrev( IBusModelValueObj value ) {
		if( rec == null ) {
			getValueRec();
		}
		if( value != null ) {
			optionalLookupPrev = value;
			getValueRec().setOptionalLookupPrev(value.getValueRec());
		}
		else {
			optionalLookupPrev = null;
			getValueRec().setOptionalLookupPrev((IBusModelValue)null);
		}
		optionalLookupPrev = value;
	}

	@Override
	public IBusModelValueObj getOptionalLookupNext() {
		return( getOptionalLookupNext( false ) );
	}

	@Override
	public IBusModelValueObj getOptionalLookupNext( boolean forceRead ) {
		if( forceRead || ( optionalLookupNext == null ) ) {
			boolean anyMissing = false;
			if( getValueRec().getOptionalNextId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelValueObj obj = ((IBusModelSchemaObj)getOrigAsValue().getSchema()).getValueTableObj().readValueByIdIdx( getValueRec().getOptionalNextId() );
				optionalLookupNext = obj;
			}
		}
		return( optionalLookupNext );
	}

	@Override
	public void setOptionalLookupNext( IBusModelValueObj value ) {
		if( rec == null ) {
			getValueRec();
		}
		if( value != null ) {
			optionalLookupNext = value;
			getValueRec().setOptionalLookupNext(value.getValueRec());
		}
		else {
			optionalLookupNext = null;
			getValueRec().setOptionalLookupNext((IBusModelValue)null);
		}
		optionalLookupNext = value;
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				rec.setPKey(getPKey());
			}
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

	@Override
	public void copyRecToOrig() {
		IBusModelValue origRec = getOrigAsValue().getValueRec();
		IBusModelValue myRec = getValueRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IBusModelValue origRec = getOrigAsValue().getValueRec();
		IBusModelValue myRec = getValueRec();
		myRec.set( origRec );
	}

	public List<IBusModelIndexObj> getAffectedIndexes() {
		List<IBusModelIndexObj> list = new LinkedList<IBusModelIndexObj>();
		IBusModelScopeObj container = getRequiredContainerScope();
		IBusModelTableObj tableDef = null;
		if( container == null ) {
			throw new RuntimeException("ValueDefObj.getAffectedIndexes() RequiredContainerScope has no value");
		}
		else if( container instanceof IBusModelTableObj ) {
			tableDef = (IBusModelTableObj)container;
		}
		else {
			throw new RuntimeException( "ValueDefObj.getAffectedIndexes() RequiredContainerScope is not an IBusModelTableObj");
		}
		Iterator<IBusModelIndexObj> cursorIndexDef = tableDef.getOptionalComponentsIndex().iterator();
		while (cursorIndexDef.hasNext())
		{
			IBusModelIndexObj indexDef = cursorIndexDef.next();

			Iterator<IBusModelIndexColObj> cursorIndexColDef = indexDef.getOptionalComponentsColumns().iterator();
			while (cursorIndexColDef.hasNext())
			{
				IBusModelIndexColObj indexColDef = cursorIndexColDef.next();
				if( indexColDef.getRequiredLookupColumn().equals(this))
				{
					list.add(indexDef);
				}
			}
		}
		return( list );
	}

	public List<IBusModelRelationObj> getAffectedRelations() {
		List<IBusModelRelationObj> list = new LinkedList<IBusModelRelationObj>();
		IBusModelScopeObj container = getRequiredContainerScope();
		IBusModelTableObj tableDef = null;
		if( container == null ) {
			throw new RuntimeException("ValueDefObj.getAffectedRelations() RequiredContainerScope has no value");
		}
		else if( container instanceof IBusModelTableObj ) {
			tableDef = (IBusModelTableObj)container;
		}
		else {
			throw new RuntimeException( "ValueDefObj.getAffectedRelations() RequiredContainerScope is not an IBusModelTableObj");
		}
		Iterator<IBusModelRelationObj> cursorRelationDef = tableDef.getOptionalComponentsRelation().iterator();
		while (cursorRelationDef.hasNext())
		{
			IBusModelRelationObj relationDef = cursorRelationDef.next();
			Iterator<IBusModelRelationColObj> cursorRelationColDef = relationDef.getOptionalComponentsColumns().iterator();
			while (cursorRelationColDef.hasNext())
			{
				IBusModelRelationColObj relationColDef = cursorRelationColDef.next();
				if( relationColDef.getRequiredLookupFromCol().equals(this))
				{
					list.add(relationDef);
				}
			}
		}
		return( list );
	}

	public List<IBusModelIndexObj> getAffectedUniqueIndexes() {
		List<IBusModelIndexObj> affectedIndexes = getAffectedIndexes();
		List<IBusModelIndexObj> list = new LinkedList<IBusModelIndexObj>();
		IBusModelScopeObj container = getRequiredContainerScope();
		IBusModelTableObj tableDef = null;
		if( container == null ) {
			throw new RuntimeException("ValueDefObj.getAffectedUniqueIndexes() RequiredContainerScope has no value");
		}
		else if( container instanceof IBusModelTableObj ) {
			tableDef = (IBusModelTableObj)container;
		}
		else {
			throw new RuntimeException( "ValueDefObj.getAffectedUniqueIndexes() RequiredContainerScope is not an IBusModelTableObj");
		}
		Iterator<IBusModelIndexObj> cursorIndexDef = affectedIndexes.iterator();
		while (cursorIndexDef.hasNext())
		{
			IBusModelIndexObj indexDef = cursorIndexDef.next();
			if( indexDef.getRequiredIsUnique())
			{
				list.add(indexDef);
			}
		}
		return( list );
	}

	public List<IBusModelRelationObj> getColumnInMemberRelations() {
		final String S_ProcName = "ValueDefObj.getColumnInMemberRelations() ";

		IBusModelScopeObj scopeDef = (IBusModelScopeObj)getObjScope();
		if( scopeDef == null)
		{
			throw new RuntimeException(S_ProcName + "OptionalParentScope is required");
		}
		else if( scopeDef instanceof IBusModelTableObj)
		{
			List<IBusModelRelationObj> list = new LinkedList<IBusModelRelationObj>();
			Iterator<IBusModelRelationObj> relations = ((IBusModelTableObj)scopeDef).getOptionalComponentsRelation().iterator();
			IBusModelRelationColObj relationCol;
			Iterator<IBusModelRelationColObj> relationColumns;
			IBusModelRelationObj relation;
			IBusModelSchema.RelationTypeEnum relType;
			while (relations.hasNext())
			{
				relation = relations.next();
				relType = relation.getRequiredRelationType();
				if( ( relType == IBusModelSchema.RelationTypeEnum.Lookup )
				 || ( relType == IBusModelSchema.RelationTypeEnum.Container )
				 || ( relType == IBusModelSchema.RelationTypeEnum.Components )
				 || ( relType == IBusModelSchema.RelationTypeEnum.Parent )
				 || ( relType == IBusModelSchema.RelationTypeEnum.Children )
				 || ( relType == IBusModelSchema.RelationTypeEnum.Owner ) )
				{
					relationColumns = relation.getOptionalComponentsColumns().iterator();
					while (relationColumns.hasNext())
					{
						relationCol = relationColumns.next();
						if( this == relationCol.getRequiredLookupFromCol().getRequiredLookupColumn() )
						{
							list.add(relation);
							break;
						}
					}
				}
			}
			return( list );
		}
		else
		{
			throw new RuntimeException(S_ProcName + "Expected scope definition to be an IBusModelTableObj");
		}
	}

	public List<IBusModelRelationObj> getColumnInComponentsRelations() {
		final String S_ProcName = "ValueDefObj.getColumnInComponentsRelations() ";

		IBusModelScopeObj container = getRequiredContainerScope();
		IBusModelTableObj tableDef = null;
		if( container == null ) {
			throw new RuntimeException("ValueDefObj.getColumnInComponentsRelations() RequiredContainerScope has no value");
		}
		else if( container instanceof IBusModelTableObj ) {
			tableDef = (IBusModelTableObj)container;
		}
		else {
			throw new RuntimeException( "ValueDefObj.getColumnInComponentsRelations() RequiredContainerScope is not an IBusModelTableObj");
		}

		IBusModelRelationColObj relationCol;
		IBusModelRelationObj relation;
		Iterator<IBusModelRelationColObj> relationColumns;
		List<IBusModelRelationObj> list = new LinkedList<IBusModelRelationObj>();
		Iterator<IBusModelRelationObj> relations = tableDef.getOptionalComponentsRelation().iterator();

		while( relations.hasNext() ) {
			relation = relations.next();
			if( relation.getRequiredRelationType() == IBusModelSchema.RelationTypeEnum.Components ) {
				relationColumns = relation.getOptionalComponentsColumns().iterator();
				while (relationColumns.hasNext()) {
					relationCol = relationColumns.next();
					if( this == relationCol.getRequiredLookupFromCol().getRequiredLookupColumn() ) {
						list.add(relation);
						break;
					}
				}
			}
		}

		return( list );
	}

	public boolean getGenerateId() {
		boolean ret;
		if( getOptionalGenerateId() != null )		 {
			ret = getOptionalGenerateId().booleanValue();
		}
		else {
			ret = false;
		}
		return( ret );
	}
}
