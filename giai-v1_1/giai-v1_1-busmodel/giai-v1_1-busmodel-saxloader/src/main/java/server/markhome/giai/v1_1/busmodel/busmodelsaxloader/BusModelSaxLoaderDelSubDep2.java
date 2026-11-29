
// Description: Java 25 XML SAX Element Handler for DelSubDep2

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.busmodel.busmodelsaxloader;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.xml.sax.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	BusModelSaxLoaderDelSubDep2Parse XML SAX Element Handler implementation
 *	for DelSubDep2.
 */
public class BusModelSaxLoaderDelSubDep2
	extends CFLibXmlCoreElementHandler
{
	public BusModelSaxLoaderDelSubDep2( BusModelSaxLoader saxLoader ) {
		super( saxLoader );
	}

	public void startElement(
		String		uri,
		String		localName,
		String		qName,
		Attributes	attrs )
	throws SAXException
	{
		final String S_ProcName = "startElement";
		IBusModelDelSubDep2Obj origBuff = null;
		IBusModelDelSubDep2EditObj editBuff = null;
		// Common XML Attributes
		String attrId = null;
		// Scope Attributes
		// Scope References
		IBusModelTenantObj refTenant = null;
		// DelDep Attributes
		String attrRelation = null;
		String attrDefSchema = null;
		// DelDep References
		IBusModelRelationObj refRelation = null;
		IBusModelSchemaDefObj refDefSchema = null;
		// DelSubDep2 Attributes
		String attrName = null;
		// DelSubDep2 References
		IBusModelDelSubDep1Obj refDelSubDep1 = null;
		// Attribute Extraction
		String attrLocalName;
		int numAttrs;
		int idxAttr;
		final String S_LocalName = "LocalName";
		try {
			assert qName.equals( "DelSubDep2" );

			BusModelSaxLoader saxLoader = (BusModelSaxLoader)getParser();
			if( saxLoader == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"getParser()" );
			}

			IBusModelSchemaObj schemaObj = saxLoader.getSchemaObj();
			if( schemaObj == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"getParser().getSchemaObj()" );
			}

			// Instantiate an edit buffer for the parsed information
			origBuff = (IBusModelDelSubDep2Obj)schemaObj.getDelSubDep2TableObj().newInstance();
			editBuff = (IBusModelDelSubDep2EditObj)origBuff.beginEdit();

			// Extract Attributes
			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Id" ) ) {
					if( attrId != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Relation" ) ) {
					if( attrRelation != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrRelation = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "DefSchema" ) ) {
					if( attrDefSchema != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrDefSchema = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "Name" ) ) {
					if( attrName != null ) {
						throw IYCFUniqueIndexViolationException.getService().getInstance( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					throw IYCFUnrecognizedAttributeException.getService().getInstance( getClass(),
						S_ProcName,
						getParser().getLocationInfo(),
						attrLocalName );
				}
			}

			// Ensure that required attributes have values
			if( ( attrRelation == null ) || ( attrRelation.length() <= 0 ) ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"Relation" );
			}
			if( attrName == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"Name" );
			}

			// Save named attributes to context
			CFLibXmlCoreContext curContext = getParser().getCurContext();
			curContext.putNamedValue( "Id", attrId );
			curContext.putNamedValue( "Relation", attrRelation );
			curContext.putNamedValue( "DefSchema", attrDefSchema );
			curContext.putNamedValue( "Name", attrName );

			// Convert string attributes to native Java types
			// and apply the converted attributes to the editBuff.

			Integer natId;
			if( ( attrId != null ) && ( attrId.length() > 0 ) ) {
				natId = Integer.valueOf( Integer.parseInt( attrId ) );
			}
			else {
				natId = null;
			}
			String natName = attrName;
			editBuff.setRequiredName( natName );

			// Get the scope/container object

			CFLibXmlCoreContext parentContext = curContext.getPrevContext();
			Object scopeObj;
			if( parentContext != null ) {
				scopeObj = parentContext.getNamedValue( "Object" );
			}
			else {
				scopeObj = null;
			}

			// Resolve and apply required Container reference

			if( scopeObj == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"scopeObj" );
			}
			else if( scopeObj instanceof IBusModelDelSubDep1Obj ) {
				refDelSubDep1 = (IBusModelDelSubDep1Obj) scopeObj;
				editBuff.setRequiredContainerDelSubDep1( refDelSubDep1 );
				refTenant = (IBusModelTenantObj)editBuff.getRequiredOwnerTenant();
			}
			else {
				throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
					S_ProcName,
					"scopeObj",
					scopeObj,
					"IBusModelDelSubDep1Obj" );
			}

			// Resolve and apply Owner reference

			if( refTenant == null ) {
				if( scopeObj instanceof IBusModelTenantObj ) {
					refTenant = (IBusModelTenantObj) scopeObj;
					editBuff.setRequiredOwnerTenant( refTenant );
				}
				else {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Owner<Tenant>" );
				}
			}

			// Lookup refRelation by qualified name
			if( ( attrRelation != null ) && ( attrRelation.length() > 0 ) ) {
				refRelation = (IBusModelRelationObj)(editBuff.getNamedObject( schemaObj.getRelationTableObj().getObjQualifyingClass(),
					attrRelation ) );
				if( refRelation == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve Relation reference qualified name \"" + attrRelation + "\" to table Relation" );
				}
			}
			else {
				refRelation = null;
			}
			editBuff.setRequiredLookupRelation( refRelation );

			// Lookup refDefSchema by qualified name
			if( ( attrDefSchema != null ) && ( attrDefSchema.length() > 0 ) ) {
				refDefSchema = (IBusModelSchemaDefObj)(editBuff.getNamedObject( schemaObj.getSchemaDefTableObj().getObjQualifyingClass(),
					attrDefSchema ) );
				if( refDefSchema == null ) {
					throw IYCFNullArgumentException.getService().getInstance( getClass(),
						S_ProcName,
						0,
						"Resolve DefSchema reference qualified name \"" + attrDefSchema + "\" to table SchemaDef" );
				}
			}
			else {
				refDefSchema = null;
			}
			editBuff.setOptionalLookupDefSchema( refDefSchema );

			IBusModelDelSubDep2Obj origDelSubDep2;
			IBusModelDelSubDep2EditObj editDelSubDep2 = editBuff;
			origDelSubDep2 = (IBusModelDelSubDep2Obj)editDelSubDep2.create();
			editDelSubDep2 = null;

			curContext.putNamedValue( "Object", origDelSubDep2 );
		}
		catch( RuntimeException e ) {
			throw new SAXException( "Near " + getParser().getLocationInfo() + ": Caught and rethrew " + e.getClass().getName() + " - " + e.getMessage(),
				e );
		}
		catch( Error e ) {
			throw new SAXException( "Near " + getParser().getLocationInfo() + ": Caught and rethrew " + e.getClass().getName() + " - " + e.getMessage() );
		}
	}

	public void endElement(
		String		uri,
		String		localName,
		String		qName )
	throws SAXException
	{
	}
}
