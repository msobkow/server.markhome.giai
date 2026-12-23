// Description: Java 25 Table Object implementation for ClearSubDep3.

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

public class BusModelClearSubDep3TableObj
	implements IBusModelClearSubDep3TableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = IBusModelClearSubDep3.CLASS_CODE;
	protected static final int backingClassCode = IBusModelClearSubDep3.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> members;
	private Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> allClearSubDep3;
	private Map< IBusModelScopeByTenantIdxKey,
		Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > > indexByTenantIdx;
	private Map< IBusModelClearDepByClearDepIdxKey,
		Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > > indexByClearDepIdx;
	private Map< IBusModelClearDepByDefSchemaIdxKey,
		Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > > indexByDefSchemaIdx;
	private Map< IBusModelClearSubDep3ByClearSubDep2IdxKey,
		Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > > indexByClearSubDep2Idx;
	private Map< IBusModelClearSubDep3ByUNameIdxKey,
		IBusModelClearSubDep3Obj > indexByUNameIdx;
	public static String TABLE_NAME = "ClearSubDep3";
	public static String TABLE_DBNAME = "clrsubdep3";

	public BusModelClearSubDep3TableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj>();
		allClearSubDep3 = null;
		indexByTenantIdx = null;
		indexByClearDepIdx = null;
		indexByDefSchemaIdx = null;
		indexByClearSubDep2Idx = null;
		indexByUNameIdx = null;
	}

	public BusModelClearSubDep3TableObj( IBusModelSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj>();
		allClearSubDep3 = null;
		indexByTenantIdx = null;
		indexByClearDepIdx = null;
		indexByDefSchemaIdx = null;
		indexByClearSubDep2Idx = null;
		indexByUNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return BusModelClearSubDep3TableObj.getRuntimeClassCode();
	}	

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	public static int getBackingClassCode() {
		return( backingClassCode );
	}

	/**
	 *	Get the runtime class code for this table; this value is only stable after the application is fully initialized.
	 *
	 *	@return runtimeClassCode
	 */
	public static int getRuntimeClassCode() {
		return( runtimeClassCode );
	}

	/**
	 *	Set the runtime class code for this table; this is done only during application initialization by the SchemaObj's <tt>initClassCodes()</tt> static method,
	 *	which will only set the class codes once and never again.  Once set, the class codes are immutable within the application.
	 *	Application programmers should never invoke this method, so it has package access only.
	 *
	 *	@param	argNewClassCode	The runtime class code to be used by clients and integrated application logic to identify this table of this schema.
	 */
	static void setRuntimeClassCode(int argNewClassCode ) {
		if (argNewClassCode <= 0) {
			throw new CFArgumentUnderflowException(BusModelClearSubDep3TableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IBusModelSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IBusModelSchemaObj value ) {
		schema = (IBusModelSchemaObj)value;
	}

	@Override
	public String getTableName() {
		return( TABLE_NAME );
	}

	@Override
	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	@Override
	public Class getObjQualifyingClass() {
		return( IBusModelSchemaDefObj.class );
	}


	@Override
	public void minimizeMemory() {
		allClearSubDep3 = null;
		indexByTenantIdx = null;
		indexByClearDepIdx = null;
		indexByDefSchemaIdx = null;
		indexByClearSubDep2Idx = null;
		indexByUNameIdx = null;
		List<IBusModelClearSubDep3Obj> toForget = new LinkedList<IBusModelClearSubDep3Obj>();
		IBusModelClearSubDep3Obj cur = null;
		Iterator<IBusModelClearSubDep3Obj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	BusModelClearSubDep3Obj.
	 */
	@Override
	public IBusModelClearSubDep3Obj newInstance() {
		IBusModelClearSubDep3Obj inst = new BusModelClearSubDep3Obj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	BusModelClearSubDep3Obj.
	 */
	@Override
	public IBusModelClearSubDep3EditObj newEditInstance( IBusModelClearSubDep3Obj orig ) {
		IBusModelClearSubDep3EditObj edit = new BusModelClearSubDep3EditObj( orig );
		return( edit );
	}

	@Override
	public IBusModelClearSubDep3Obj realiseClearSubDep3( IBusModelClearSubDep3Obj Obj ) {
		IBusModelClearSubDep3Obj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IBusModelClearSubDep3Obj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IBusModelClearSubDep3Obj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IBusModelScopeByTenantIdxKey keyTenantIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryScope().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByClearDepIdx != null ) {
				IBusModelClearDepByClearDepIdxKey keyClearDepIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByClearDepIdxKey();
				keyClearDepIdx.setRequiredRelationId( keepObj.getRequiredRelationId() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapClearDepIdx = indexByClearDepIdx.get( keyClearDepIdx );
				if( mapClearDepIdx != null ) {
					indexByClearDepIdx.remove( keyClearDepIdx );
				}
			}

			if( indexByDefSchemaIdx != null ) {
				IBusModelClearDepByDefSchemaIdxKey keyDefSchemaIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					indexByDefSchemaIdx.remove( keyDefSchemaIdx );
				}
			}

			if( indexByClearSubDep2Idx != null ) {
				IBusModelClearSubDep3ByClearSubDep2IdxKey keyClearSubDep2Idx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByClearSubDep2IdxKey();
				keyClearSubDep2Idx.setRequiredClearSubDep2Id( keepObj.getRequiredClearSubDep2Id() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapClearSubDep2Idx = indexByClearSubDep2Idx.get( keyClearSubDep2Idx );
				if( mapClearSubDep2Idx != null ) {
					mapClearSubDep2Idx.remove( keepObj.getPKey() );
					if( mapClearSubDep2Idx.size() <= 0 ) {
						indexByClearSubDep2Idx.remove( keyClearSubDep2Idx );
					}
				}
			}

			if( indexByUNameIdx != null ) {
				IBusModelClearSubDep3ByUNameIdxKey keyUNameIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByUNameIdxKey();
				keyUNameIdx.setRequiredClearSubDep2Id( keepObj.getRequiredClearSubDep2Id() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}
			// Keep passing the new object because it's the one with the record
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (IBusModelClearSubDep3Obj)schema.getClearDepTableObj().realiseClearDep( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IBusModelScopeByTenantIdxKey keyTenantIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryScope().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByClearDepIdx != null ) {
				IBusModelClearDepByClearDepIdxKey keyClearDepIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByClearDepIdxKey();
				keyClearDepIdx.setRequiredRelationId( keepObj.getRequiredRelationId() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapClearDepIdx = indexByClearDepIdx.get( keyClearDepIdx );
				if( mapClearDepIdx != null ) {
					mapClearDepIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDefSchemaIdx != null ) {
				IBusModelClearDepByDefSchemaIdxKey keyDefSchemaIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					mapDefSchemaIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByClearSubDep2Idx != null ) {
				IBusModelClearSubDep3ByClearSubDep2IdxKey keyClearSubDep2Idx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByClearSubDep2IdxKey();
				keyClearSubDep2Idx.setRequiredClearSubDep2Id( keepObj.getRequiredClearSubDep2Id() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapClearSubDep2Idx = indexByClearSubDep2Idx.get( keyClearSubDep2Idx );
				if( mapClearSubDep2Idx != null ) {
					mapClearSubDep2Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				IBusModelClearSubDep3ByUNameIdxKey keyUNameIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByUNameIdxKey();
				keyUNameIdx.setRequiredClearSubDep2Id( keepObj.getRequiredClearSubDep2Id() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( allClearSubDep3 != null ) {
				allClearSubDep3.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IBusModelClearSubDep3Obj)schema.getClearDepTableObj().realiseClearDep( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allClearSubDep3 != null ) {
				allClearSubDep3.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IBusModelScopeByTenantIdxKey keyTenantIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryScope().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByClearDepIdx != null ) {
				IBusModelClearDepByClearDepIdxKey keyClearDepIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByClearDepIdxKey();
				keyClearDepIdx.setRequiredRelationId( keepObj.getRequiredRelationId() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapClearDepIdx = indexByClearDepIdx.get( keyClearDepIdx );
				if( mapClearDepIdx != null ) {
					mapClearDepIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDefSchemaIdx != null ) {
				IBusModelClearDepByDefSchemaIdxKey keyDefSchemaIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					mapDefSchemaIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByClearSubDep2Idx != null ) {
				IBusModelClearSubDep3ByClearSubDep2IdxKey keyClearSubDep2Idx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByClearSubDep2IdxKey();
				keyClearSubDep2Idx.setRequiredClearSubDep2Id( keepObj.getRequiredClearSubDep2Id() );
				Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > mapClearSubDep2Idx = indexByClearSubDep2Idx.get( keyClearSubDep2Idx );
				if( mapClearSubDep2Idx != null ) {
					mapClearSubDep2Idx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				IBusModelClearSubDep3ByUNameIdxKey keyUNameIdx =
					schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByUNameIdxKey();
				keyUNameIdx.setRequiredClearSubDep2Id( keepObj.getRequiredClearSubDep2Id() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IBusModelClearSubDep3Obj createClearSubDep3( IBusModelClearSubDep3Obj Obj ) {
		IBusModelClearSubDep3Obj obj = Obj;
		IBusModelClearSubDep3 rec = obj.getClearSubDep3Rec();
		schema.getBusModelBackingStore().getTableClearSubDep3().createClearSubDep3(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IBusModelClearSubDep3Obj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IBusModelClearSubDep3Obj readClearSubDep3( $implCommaIJavaOptAtomType$ pkey ) {
		return( readClearSubDep3( pkey, false ) );
	}

	@Override
	public IBusModelClearSubDep3Obj readClearSubDep3( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IBusModelClearSubDep3Obj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IBusModelClearSubDep3 readRec = schema.getBusModelBackingStore().getTableClearSubDep3().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = (IBusModelClearSubDep3Obj)schema.getScopeTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IBusModelClearSubDep3Obj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IBusModelClearSubDep3Obj readCachedClearSubDep3( $implCommaIJavaOptAtomType$ pkey ) {
		IBusModelClearSubDep3Obj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeClearSubDep3( IBusModelClearSubDep3Obj obj )
	{
		final String S_ProcName = "BusModelClearSubDep3TableObj.reallyDeepDisposeClearSubDep3() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IBusModelClearSubDep3Obj existing = readCachedClearSubDep3( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IBusModelClearSubDep3ByClearSubDep2IdxKey keyClearSubDep2Idx = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByClearSubDep2IdxKey();
		keyClearSubDep2Idx.setRequiredClearSubDep2Id( existing.getRequiredClearSubDep2Id() );

		IBusModelClearSubDep3ByUNameIdxKey keyUNameIdx = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByUNameIdxKey();
		keyUNameIdx.setRequiredClearSubDep2Id( existing.getRequiredClearSubDep2Id() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );



		if( indexByClearSubDep2Idx != null ) {
			if( indexByClearSubDep2Idx.containsKey( keyClearSubDep2Idx ) ) {
				indexByClearSubDep2Idx.get( keyClearSubDep2Idx ).remove( pkey );
				if( indexByClearSubDep2Idx.get( keyClearSubDep2Idx ).size() <= 0 ) {
					indexByClearSubDep2Idx.remove( keyClearSubDep2Idx );
				}
			}
		}

		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}


		schema.getClearDepTableObj().reallyDeepDisposeClearDep( obj );
	}
	@Override
	public void deepDisposeClearSubDep3( $implCommaIJavaOptAtomType$ pkey ) {
		IBusModelClearSubDep3Obj obj = readCachedClearSubDep3( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IBusModelClearSubDep3Obj lockClearSubDep3( $implCommaIJavaOptAtomType$ pkey ) {
		IBusModelClearSubDep3Obj locked = null;
		IBusModelClearSubDep3 lockRec = schema.getBusModelBackingStore().getTableClearSubDep3().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IBusModelClearSubDep3Obj)schema.getScopeTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IBusModelClearSubDep3Obj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockClearSubDep3", pkey );
		}
		return( locked );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readAllClearSubDep3() {
		return( readAllClearSubDep3( false ) );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readAllClearSubDep3( boolean forceRead ) {
		final String S_ProcName = "readAllClearSubDep3";
		if( ( allClearSubDep3 == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> map = new HashMap<$implCommaIJavaOptAtomType$,IBusModelClearSubDep3Obj>();
			allClearSubDep3 = map;
			IBusModelClearSubDep3[] recList = schema.getBusModelBackingStore().getTableClearSubDep3().readAllDerived( null );
			IBusModelClearSubDep3 rec;
			IBusModelClearSubDep3Obj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IBusModelClearSubDep3Obj)schema.getScopeTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IBusModelClearSubDep3Obj realised = (IBusModelClearSubDep3Obj)obj.realise();
			}
		}
		int len = allClearSubDep3.size();
		IBusModelClearSubDep3Obj arr[] = new IBusModelClearSubDep3Obj[len];
		Iterator<IBusModelClearSubDep3Obj> valIter = allClearSubDep3.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IBusModelClearSubDep3Obj> arrayList = new ArrayList<IBusModelClearSubDep3Obj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IBusModelClearSubDep3Obj> cmp = new Comparator<IBusModelClearSubDep3Obj>() {
			@Override
			public int compare( IBusModelClearSubDep3Obj lhs, IBusModelClearSubDep3Obj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IBusModelClearSubDep3Obj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readCachedAllClearSubDep3() {
		final String S_ProcName = "readCachedAllClearSubDep3";
		ArrayList<IBusModelClearSubDep3Obj> arrayList = new ArrayList<IBusModelClearSubDep3Obj>();
		if( allClearSubDep3 != null ) {
			int len = allClearSubDep3.size();
			IBusModelClearSubDep3Obj arr[] = new IBusModelClearSubDep3Obj[len];
			Iterator<IBusModelClearSubDep3Obj> valIter = allClearSubDep3.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<IBusModelClearSubDep3Obj> cmp = new Comparator<IBusModelClearSubDep3Obj>() {
			public int compare( IBusModelClearSubDep3Obj lhs, IBusModelClearSubDep3Obj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IBusModelClearSubDep3Obj readClearSubDep3ByIdIdx( ICFKeyHash384 Id )
	{
		return( readClearSubDep3ByIdIdx( Id,
			false ) );
	}

	@Override
	public IBusModelClearSubDep3Obj readClearSubDep3ByIdIdx( ICFKeyHash384 Id, boolean forceRead )
	{
		IBusModelClearSubDep3Obj obj = readClearSubDep3( Id, forceRead );
		return( obj );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readClearSubDep3ByTenantIdx( ICFKeyHash384 TenantId )
	{
		return( readClearSubDep3ByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readClearSubDep3ByTenantIdx( ICFKeyHash384 TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readClearSubDep3ByTenantIdx";
		IBusModelScopeByTenantIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IBusModelScopeByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj>();
			IBusModelScopeObj obj;
			IBusModelScope[] recList = schema.getBusModelBackingStore().getTableScope().readDerivedByTenantIdx( null,
				TenantId );
			IBusModelScope rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IBusModelClearSubDep3Obj)schema.getScopeTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IBusModelClearSubDep3Obj realised = (IBusModelClearSubDep3Obj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IBusModelClearSubDep3Obj arr[] = new IBusModelClearSubDep3Obj[len];
		Iterator<IBusModelClearSubDep3Obj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IBusModelClearSubDep3Obj> arrayList = new ArrayList<IBusModelClearSubDep3Obj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IBusModelClearSubDep3Obj> cmp = new Comparator<IBusModelClearSubDep3Obj>() {
			@Override
			public int compare( IBusModelClearSubDep3Obj lhs, IBusModelClearSubDep3Obj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IBusModelClearSubDep3Obj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readClearSubDep3ByClearDepIdx( ICFKeyHash384 RelationId )
	{
		return( readClearSubDep3ByClearDepIdx( RelationId,
			false ) );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readClearSubDep3ByClearDepIdx( ICFKeyHash384 RelationId,
		boolean forceRead )
	{
		final String S_ProcName = "readClearSubDep3ByClearDepIdx";
		IBusModelClearDepByClearDepIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByClearDepIdxKey();
		key.setRequiredRelationId( RelationId );
		Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict;
		if( indexByClearDepIdx == null ) {
			indexByClearDepIdx = new HashMap< IBusModelClearDepByClearDepIdxKey,
				Map< $implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > >();
		}
		if( ( ! forceRead ) && indexByClearDepIdx.containsKey( key ) ) {
			dict = indexByClearDepIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj>();
			IBusModelClearDepObj obj;
			IBusModelClearDep[] recList = schema.getBusModelBackingStore().getTableClearDep().readDerivedByClearDepIdx( null,
				RelationId );
			IBusModelClearDep rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IBusModelClearSubDep3Obj)schema.getScopeTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IBusModelClearSubDep3Obj realised = (IBusModelClearSubDep3Obj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClearDepIdx.put( key, dict );
		}
		int len = dict.size();
		IBusModelClearSubDep3Obj arr[] = new IBusModelClearSubDep3Obj[len];
		Iterator<IBusModelClearSubDep3Obj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IBusModelClearSubDep3Obj> arrayList = new ArrayList<IBusModelClearSubDep3Obj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IBusModelClearSubDep3Obj> cmp = new Comparator<IBusModelClearSubDep3Obj>() {
			@Override
			public int compare( IBusModelClearSubDep3Obj lhs, IBusModelClearSubDep3Obj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IBusModelClearSubDep3Obj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readClearSubDep3ByDefSchemaIdx( ICFKeyHash384 DefSchemaId )
	{
		return( readClearSubDep3ByDefSchemaIdx( DefSchemaId,
			false ) );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readClearSubDep3ByDefSchemaIdx( ICFKeyHash384 DefSchemaId,
		boolean forceRead )
	{
		final String S_ProcName = "readClearSubDep3ByDefSchemaIdx";
		IBusModelClearDepByDefSchemaIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( DefSchemaId );
		Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict;
		if( indexByDefSchemaIdx == null ) {
			indexByDefSchemaIdx = new HashMap< IBusModelClearDepByDefSchemaIdxKey,
				Map< $implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > >();
		}
		if( ( ! forceRead ) && indexByDefSchemaIdx.containsKey( key ) ) {
			dict = indexByDefSchemaIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj>();
			IBusModelClearDepObj obj;
			IBusModelClearDep[] recList = schema.getBusModelBackingStore().getTableClearDep().readDerivedByDefSchemaIdx( null,
				DefSchemaId );
			IBusModelClearDep rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IBusModelClearSubDep3Obj)schema.getScopeTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IBusModelClearSubDep3Obj realised = (IBusModelClearSubDep3Obj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByDefSchemaIdx.put( key, dict );
		}
		int len = dict.size();
		IBusModelClearSubDep3Obj arr[] = new IBusModelClearSubDep3Obj[len];
		Iterator<IBusModelClearSubDep3Obj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IBusModelClearSubDep3Obj> arrayList = new ArrayList<IBusModelClearSubDep3Obj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IBusModelClearSubDep3Obj> cmp = new Comparator<IBusModelClearSubDep3Obj>() {
			@Override
			public int compare( IBusModelClearSubDep3Obj lhs, IBusModelClearSubDep3Obj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IBusModelClearSubDep3Obj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readClearSubDep3ByClearSubDep2Idx( ICFKeyHash384 ClearSubDep2Id )
	{
		return( readClearSubDep3ByClearSubDep2Idx( ClearSubDep2Id,
			false ) );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readClearSubDep3ByClearSubDep2Idx( ICFKeyHash384 ClearSubDep2Id,
		boolean forceRead )
	{
		final String S_ProcName = "readClearSubDep3ByClearSubDep2Idx";
		IBusModelClearSubDep3ByClearSubDep2IdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByClearSubDep2IdxKey();
		key.setRequiredClearSubDep2Id( ClearSubDep2Id );
		Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict;
		if( indexByClearSubDep2Idx == null ) {
			indexByClearSubDep2Idx = new HashMap< IBusModelClearSubDep3ByClearSubDep2IdxKey,
				Map< $implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > >();
		}
		if( ( ! forceRead ) && indexByClearSubDep2Idx.containsKey( key ) ) {
			dict = indexByClearSubDep2Idx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj>();
			IBusModelClearSubDep3Obj obj;
			IBusModelClearSubDep3[] recList = schema.getBusModelBackingStore().getTableClearSubDep3().readDerivedByClearSubDep2Idx( null,
				ClearSubDep2Id );
			IBusModelClearSubDep3 rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IBusModelClearSubDep3Obj)schema.getScopeTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IBusModelClearSubDep3Obj realised = (IBusModelClearSubDep3Obj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClearSubDep2Idx.put( key, dict );
		}
		int len = dict.size();
		IBusModelClearSubDep3Obj arr[] = new IBusModelClearSubDep3Obj[len];
		Iterator<IBusModelClearSubDep3Obj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IBusModelClearSubDep3Obj> arrayList = new ArrayList<IBusModelClearSubDep3Obj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IBusModelClearSubDep3Obj> cmp = new Comparator<IBusModelClearSubDep3Obj>() {
			@Override
			public int compare( IBusModelClearSubDep3Obj lhs, IBusModelClearSubDep3Obj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IBusModelClearSubDep3Obj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IBusModelClearSubDep3Obj readClearSubDep3ByUNameIdx( ICFKeyHash384 ClearSubDep2Id,
		String Name )
	{
		return( readClearSubDep3ByUNameIdx( ClearSubDep2Id,
			Name,
			false ) );
	}

	@Override
	public IBusModelClearSubDep3Obj readClearSubDep3ByUNameIdx( ICFKeyHash384 ClearSubDep2Id,
		String Name, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IBusModelClearSubDep3ByUNameIdxKey,
				IBusModelClearSubDep3Obj >();
		}
		IBusModelClearSubDep3ByUNameIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByUNameIdxKey();
		key.setRequiredClearSubDep2Id( ClearSubDep2Id );
		key.setRequiredName( Name );
		IBusModelClearSubDep3Obj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			IBusModelClearSubDep3 rec = schema.getBusModelBackingStore().getTableClearSubDep3().readDerivedByUNameIdx( null,
				ClearSubDep2Id,
				Name );
			if( rec != null ) {
				obj = (IBusModelClearSubDep3Obj)schema.getScopeTableObj().constructByClassCode( rec.getClassCode() );
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IBusModelClearSubDep3Obj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IBusModelClearSubDep3Obj readCachedClearSubDep3ByIdIdx( ICFKeyHash384 Id )
	{
		IBusModelClearSubDep3Obj obj = null;
		obj = readCachedClearSubDep3( Id );
		return( obj );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readCachedClearSubDep3ByTenantIdx( ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "readCachedClearSubDep3ByTenantIdx";
		IBusModelScopeByTenantIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IBusModelClearSubDep3Obj> arrayList = new ArrayList<IBusModelClearSubDep3Obj>();
		if( indexByTenantIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IBusModelClearSubDep3Obj arr[] = new IBusModelClearSubDep3Obj[len];
				Iterator<IBusModelClearSubDep3Obj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IBusModelClearSubDep3Obj obj;
			Iterator<IBusModelClearSubDep3Obj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IBusModelClearSubDep3Obj> cmp = new Comparator<IBusModelClearSubDep3Obj>() {
			@Override
			public int compare( IBusModelClearSubDep3Obj lhs, IBusModelClearSubDep3Obj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readCachedClearSubDep3ByClearDepIdx( ICFKeyHash384 RelationId )
	{
		final String S_ProcName = "readCachedClearSubDep3ByClearDepIdx";
		IBusModelClearDepByClearDepIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByClearDepIdxKey();
		key.setRequiredRelationId( RelationId );
		ArrayList<IBusModelClearSubDep3Obj> arrayList = new ArrayList<IBusModelClearSubDep3Obj>();
		if( indexByClearDepIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict;
			if( indexByClearDepIdx.containsKey( key ) ) {
				dict = indexByClearDepIdx.get( key );
				int len = dict.size();
				IBusModelClearSubDep3Obj arr[] = new IBusModelClearSubDep3Obj[len];
				Iterator<IBusModelClearSubDep3Obj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IBusModelClearSubDep3Obj obj;
			Iterator<IBusModelClearSubDep3Obj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IBusModelClearSubDep3Obj> cmp = new Comparator<IBusModelClearSubDep3Obj>() {
			@Override
			public int compare( IBusModelClearSubDep3Obj lhs, IBusModelClearSubDep3Obj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readCachedClearSubDep3ByDefSchemaIdx( ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "readCachedClearSubDep3ByDefSchemaIdx";
		IBusModelClearDepByDefSchemaIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( DefSchemaId );
		ArrayList<IBusModelClearSubDep3Obj> arrayList = new ArrayList<IBusModelClearSubDep3Obj>();
		if( indexByDefSchemaIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict;
			if( indexByDefSchemaIdx.containsKey( key ) ) {
				dict = indexByDefSchemaIdx.get( key );
				int len = dict.size();
				IBusModelClearSubDep3Obj arr[] = new IBusModelClearSubDep3Obj[len];
				Iterator<IBusModelClearSubDep3Obj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IBusModelClearSubDep3Obj obj;
			Iterator<IBusModelClearSubDep3Obj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IBusModelClearSubDep3Obj> cmp = new Comparator<IBusModelClearSubDep3Obj>() {
			@Override
			public int compare( IBusModelClearSubDep3Obj lhs, IBusModelClearSubDep3Obj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> readCachedClearSubDep3ByClearSubDep2Idx( ICFKeyHash384 ClearSubDep2Id )
	{
		final String S_ProcName = "readCachedClearSubDep3ByClearSubDep2Idx";
		IBusModelClearSubDep3ByClearSubDep2IdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByClearSubDep2IdxKey();
		key.setRequiredClearSubDep2Id( ClearSubDep2Id );
		ArrayList<IBusModelClearSubDep3Obj> arrayList = new ArrayList<IBusModelClearSubDep3Obj>();
		if( indexByClearSubDep2Idx != null ) {
			Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict;
			if( indexByClearSubDep2Idx.containsKey( key ) ) {
				dict = indexByClearSubDep2Idx.get( key );
				int len = dict.size();
				IBusModelClearSubDep3Obj arr[] = new IBusModelClearSubDep3Obj[len];
				Iterator<IBusModelClearSubDep3Obj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IBusModelClearSubDep3Obj obj;
			Iterator<IBusModelClearSubDep3Obj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IBusModelClearSubDep3Obj> cmp = new Comparator<IBusModelClearSubDep3Obj>() {
			@Override
			public int compare( IBusModelClearSubDep3Obj lhs, IBusModelClearSubDep3Obj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IBusModelClearSubDep3Obj readCachedClearSubDep3ByUNameIdx( ICFKeyHash384 ClearSubDep2Id,
		String Name )
	{
		IBusModelClearSubDep3Obj obj = null;
		IBusModelClearSubDep3ByUNameIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByUNameIdxKey();
		key.setRequiredClearSubDep2Id( ClearSubDep2Id );
		key.setRequiredName( Name );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<IBusModelClearSubDep3Obj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getRec().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<IBusModelClearSubDep3Obj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	@Override
	public void deepDisposeClearSubDep3ByIdIdx( ICFKeyHash384 Id )
	{
		IBusModelClearSubDep3Obj obj = readCachedClearSubDep3ByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeClearSubDep3ByTenantIdx( ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "deepDisposeClearSubDep3ByTenantIdx";
		IBusModelClearSubDep3Obj obj;
		List<IBusModelClearSubDep3Obj> arrayList = readCachedClearSubDep3ByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IBusModelClearSubDep3Obj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeClearSubDep3ByClearDepIdx( ICFKeyHash384 RelationId )
	{
		final String S_ProcName = "deepDisposeClearSubDep3ByClearDepIdx";
		IBusModelClearSubDep3Obj obj;
		List<IBusModelClearSubDep3Obj> arrayList = readCachedClearSubDep3ByClearDepIdx( RelationId );
		if( arrayList != null )  {
			Iterator<IBusModelClearSubDep3Obj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeClearSubDep3ByDefSchemaIdx( ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "deepDisposeClearSubDep3ByDefSchemaIdx";
		IBusModelClearSubDep3Obj obj;
		List<IBusModelClearSubDep3Obj> arrayList = readCachedClearSubDep3ByDefSchemaIdx( DefSchemaId );
		if( arrayList != null )  {
			Iterator<IBusModelClearSubDep3Obj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeClearSubDep3ByClearSubDep2Idx( ICFKeyHash384 ClearSubDep2Id )
	{
		final String S_ProcName = "deepDisposeClearSubDep3ByClearSubDep2Idx";
		IBusModelClearSubDep3Obj obj;
		List<IBusModelClearSubDep3Obj> arrayList = readCachedClearSubDep3ByClearSubDep2Idx( ClearSubDep2Id );
		if( arrayList != null )  {
			Iterator<IBusModelClearSubDep3Obj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeClearSubDep3ByUNameIdx( ICFKeyHash384 ClearSubDep2Id,
		String Name )
	{
		IBusModelClearSubDep3Obj obj = readCachedClearSubDep3ByUNameIdx( ClearSubDep2Id,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IBusModelClearSubDep3Obj updateClearSubDep3( IBusModelClearSubDep3Obj Obj ) {
		IBusModelClearSubDep3Obj obj = Obj;
		schema.getBusModelBackingStore().getTableClearSubDep3().updateClearSubDep3( null,
			Obj.getClearSubDep3Rec() );
		if( Obj.getClassCode() == ((IBusModelSchemaObj)getSchema()).getClearSubDep3TableObj().getClassCode() ) {
			obj = (IBusModelClearSubDep3Obj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteClearSubDep3( IBusModelClearSubDep3Obj Obj ) {
		IBusModelClearSubDep3Obj obj = Obj;
		schema.getBusModelBackingStore().getTableClearSubDep3().deleteClearSubDep3( null,
			obj.getClearSubDep3Rec() );
		Obj.forget();
	}

	@Override
	public void deleteClearSubDep3ByIdIdx( ICFKeyHash384 Id )
	{
		IBusModelClearSubDep3Obj obj = readClearSubDep3(Id);
		if( obj != null ) {
			IBusModelClearSubDep3EditObj editObj = (IBusModelClearSubDep3EditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IBusModelClearSubDep3EditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeClearSubDep3ByIdIdx( Id );
	}

	@Override
	public void deleteClearSubDep3ByTenantIdx( ICFKeyHash384 TenantId )
	{
		IBusModelScopeByTenantIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IBusModelScopeByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict = indexByTenantIdx.get( key );
			schema.getBusModelBackingStore().getTableClearSubDep3().deleteClearSubDep3ByTenantIdx( null,
				TenantId );
			Iterator<IBusModelClearSubDep3Obj> iter = dict.values().iterator();
			IBusModelClearSubDep3Obj obj;
			List<IBusModelClearSubDep3Obj> toForget = new LinkedList<IBusModelClearSubDep3Obj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantIdx.remove( key );
		}
		else {
			schema.getBusModelBackingStore().getTableClearSubDep3().deleteClearSubDep3ByTenantIdx( null,
				TenantId );
		}
		deepDisposeClearSubDep3ByTenantIdx( TenantId );
	}

	@Override
	public void deleteClearSubDep3ByClearDepIdx( ICFKeyHash384 RelationId )
	{
		IBusModelClearDepByClearDepIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByClearDepIdxKey();
		key.setRequiredRelationId( RelationId );
		if( indexByClearDepIdx == null ) {
			indexByClearDepIdx = new HashMap< IBusModelClearDepByClearDepIdxKey,
				Map< $implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > >();
		}
		if( indexByClearDepIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict = indexByClearDepIdx.get( key );
			schema.getBusModelBackingStore().getTableClearSubDep3().deleteClearSubDep3ByClearDepIdx( null,
				RelationId );
			Iterator<IBusModelClearSubDep3Obj> iter = dict.values().iterator();
			IBusModelClearSubDep3Obj obj;
			List<IBusModelClearSubDep3Obj> toForget = new LinkedList<IBusModelClearSubDep3Obj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByClearDepIdx.remove( key );
		}
		else {
			schema.getBusModelBackingStore().getTableClearSubDep3().deleteClearSubDep3ByClearDepIdx( null,
				RelationId );
		}
		deepDisposeClearSubDep3ByClearDepIdx( RelationId );
	}

	@Override
	public void deleteClearSubDep3ByDefSchemaIdx( ICFKeyHash384 DefSchemaId )
	{
		IBusModelClearDepByDefSchemaIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearDep().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( DefSchemaId );
		if( indexByDefSchemaIdx == null ) {
			indexByDefSchemaIdx = new HashMap< IBusModelClearDepByDefSchemaIdxKey,
				Map< $implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > >();
		}
		if( indexByDefSchemaIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict = indexByDefSchemaIdx.get( key );
			schema.getBusModelBackingStore().getTableClearSubDep3().deleteClearSubDep3ByDefSchemaIdx( null,
				DefSchemaId );
			Iterator<IBusModelClearSubDep3Obj> iter = dict.values().iterator();
			IBusModelClearSubDep3Obj obj;
			List<IBusModelClearSubDep3Obj> toForget = new LinkedList<IBusModelClearSubDep3Obj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByDefSchemaIdx.remove( key );
		}
		else {
			schema.getBusModelBackingStore().getTableClearSubDep3().deleteClearSubDep3ByDefSchemaIdx( null,
				DefSchemaId );
		}
		deepDisposeClearSubDep3ByDefSchemaIdx( DefSchemaId );
	}

	@Override
	public void deleteClearSubDep3ByClearSubDep2Idx( ICFKeyHash384 ClearSubDep2Id )
	{
		IBusModelClearSubDep3ByClearSubDep2IdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByClearSubDep2IdxKey();
		key.setRequiredClearSubDep2Id( ClearSubDep2Id );
		if( indexByClearSubDep2Idx == null ) {
			indexByClearSubDep2Idx = new HashMap< IBusModelClearSubDep3ByClearSubDep2IdxKey,
				Map< $implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj > >();
		}
		if( indexByClearSubDep2Idx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IBusModelClearSubDep3Obj> dict = indexByClearSubDep2Idx.get( key );
			schema.getBusModelBackingStore().getTableClearSubDep3().deleteClearSubDep3ByClearSubDep2Idx( null,
				ClearSubDep2Id );
			Iterator<IBusModelClearSubDep3Obj> iter = dict.values().iterator();
			IBusModelClearSubDep3Obj obj;
			List<IBusModelClearSubDep3Obj> toForget = new LinkedList<IBusModelClearSubDep3Obj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByClearSubDep2Idx.remove( key );
		}
		else {
			schema.getBusModelBackingStore().getTableClearSubDep3().deleteClearSubDep3ByClearSubDep2Idx( null,
				ClearSubDep2Id );
		}
		deepDisposeClearSubDep3ByClearSubDep2Idx( ClearSubDep2Id );
	}

	@Override
	public void deleteClearSubDep3ByUNameIdx( ICFKeyHash384 ClearSubDep2Id,
		String Name )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IBusModelClearSubDep3ByUNameIdxKey,
				IBusModelClearSubDep3Obj >();
		}
		IBusModelClearSubDep3ByUNameIdxKey key = schema.getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep3().newByUNameIdxKey();
		key.setRequiredClearSubDep2Id( ClearSubDep2Id );
		key.setRequiredName( Name );
		IBusModelClearSubDep3Obj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			schema.getBusModelBackingStore().getTableClearSubDep3().deleteClearSubDep3ByUNameIdx( null,
				ClearSubDep2Id,
				Name );
			obj.forget();
		}
		else {
			schema.getBusModelBackingStore().getTableClearSubDep3().deleteClearSubDep3ByUNameIdx( null,
				ClearSubDep2Id,
				Name );
		}
		deepDisposeClearSubDep3ByUNameIdx( ClearSubDep2Id,
				Name );
	}
}
