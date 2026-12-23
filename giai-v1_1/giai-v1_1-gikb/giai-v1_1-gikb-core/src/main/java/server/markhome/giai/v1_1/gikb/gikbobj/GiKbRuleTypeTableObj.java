// Description: Java 25 Table Object implementation for RuleType.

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

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbRuleTypeTableObj
	implements IGiKbRuleTypeTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbRuleType.CLASS_CODE;
	protected static final int backingClassCode = IGiKbRuleType.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IGiKbRuleTypeObj> members;
	private Map<$implCommaIJavaOptAtomType$, IGiKbRuleTypeObj> allRuleType;
	private Map< IGiKbRuleTypeByNameIdxKey,
		IGiKbRuleTypeObj > indexByNameIdx;
	public static String TABLE_NAME = "RuleType";
	public static String TABLE_DBNAME = "kbruletype";

	public GiKbRuleTypeTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IGiKbRuleTypeObj>();
		allRuleType = null;
		indexByNameIdx = null;
	}

	public GiKbRuleTypeTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IGiKbRuleTypeObj>();
		allRuleType = null;
		indexByNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbRuleTypeTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbRuleTypeTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = (IGiKbSchemaObj)value;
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
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allRuleType = null;
		indexByNameIdx = null;
		List<IGiKbRuleTypeObj> toForget = new LinkedList<IGiKbRuleTypeObj>();
		IGiKbRuleTypeObj cur = null;
		Iterator<IGiKbRuleTypeObj> iter = members.values().iterator();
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
	 *	GiKbRuleTypeObj.
	 */
	@Override
	public IGiKbRuleTypeObj newInstance() {
		IGiKbRuleTypeObj inst = new GiKbRuleTypeObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbRuleTypeObj.
	 */
	@Override
	public IGiKbRuleTypeEditObj newEditInstance( IGiKbRuleTypeObj orig ) {
		IGiKbRuleTypeEditObj edit = new GiKbRuleTypeEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbRuleTypeObj constructByClassCode( int backingClassCode ) {
		IGiKbRuleTypeObj obj = null;
		if( backingClassCode == IGiKbRuleType.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getRuleTypeTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbRuleTypeObj realiseRuleType( IGiKbRuleTypeObj Obj ) {
		IGiKbRuleTypeObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IGiKbRuleTypeObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbRuleTypeObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByNameIdx != null ) {
				IGiKbRuleTypeByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleType().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByNameIdx != null ) {
				IGiKbRuleTypeByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleType().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( allRuleType != null ) {
				allRuleType.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allRuleType != null ) {
				allRuleType.put( keepObj.getPKey(), keepObj );
			}

			if( indexByNameIdx != null ) {
				IGiKbRuleTypeByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleType().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbRuleTypeObj createRuleType( IGiKbRuleTypeObj Obj ) {
		IGiKbRuleTypeObj obj = Obj;
		IGiKbRuleType rec = obj.getRuleTypeRec();
		schema.getGiKbBackingStore().getTableRuleType().createRuleType(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbRuleTypeObj readRuleType( $implCommaIJavaOptAtomType$ pkey ) {
		return( readRuleType( pkey, false ) );
	}

	@Override
	public IGiKbRuleTypeObj readRuleType( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IGiKbRuleTypeObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbRuleType readRec = schema.getGiKbBackingStore().getTableRuleType().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getRuleTypeTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbRuleTypeObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbRuleTypeObj readCachedRuleType( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbRuleTypeObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeRuleType( IGiKbRuleTypeObj obj )
	{
		final String S_ProcName = "GiKbRuleTypeTableObj.reallyDeepDisposeRuleType() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IGiKbRuleTypeObj existing = readCachedRuleType( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbRuleTypeByNameIdxKey keyNameIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleType().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );



		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}


	}
	@Override
	public void deepDisposeRuleType( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbRuleTypeObj obj = readCachedRuleType( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbRuleTypeObj lockRuleType( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbRuleTypeObj locked = null;
		IGiKbRuleType lockRec = schema.getGiKbBackingStore().getTableRuleType().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getRuleTypeTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbRuleTypeObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockRuleType", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbRuleTypeObj> readAllRuleType() {
		return( readAllRuleType( false ) );
	}

	@Override
	public List<IGiKbRuleTypeObj> readAllRuleType( boolean forceRead ) {
		final String S_ProcName = "readAllRuleType";
		if( ( allRuleType == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbRuleTypeObj> map = new HashMap<$implCommaIJavaOptAtomType$,IGiKbRuleTypeObj>();
			allRuleType = map;
			IGiKbRuleType[] recList = schema.getGiKbBackingStore().getTableRuleType().readAllDerived( null );
			IGiKbRuleType rec;
			IGiKbRuleTypeObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbRuleTypeObj realised = (IGiKbRuleTypeObj)obj.realise();
			}
		}
		int len = allRuleType.size();
		IGiKbRuleTypeObj arr[] = new IGiKbRuleTypeObj[len];
		Iterator<IGiKbRuleTypeObj> valIter = allRuleType.values().iterator();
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
		ArrayList<IGiKbRuleTypeObj> arrayList = new ArrayList<IGiKbRuleTypeObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbRuleTypeObj> cmp = new Comparator<IGiKbRuleTypeObj>() {
			@Override
			public int compare( IGiKbRuleTypeObj lhs, IGiKbRuleTypeObj rhs ) {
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
		List<IGiKbRuleTypeObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbRuleTypeObj> readCachedAllRuleType() {
		final String S_ProcName = "readCachedAllRuleType";
		ArrayList<IGiKbRuleTypeObj> arrayList = new ArrayList<IGiKbRuleTypeObj>();
		if( allRuleType != null ) {
			int len = allRuleType.size();
			IGiKbRuleTypeObj arr[] = new IGiKbRuleTypeObj[len];
			Iterator<IGiKbRuleTypeObj> valIter = allRuleType.values().iterator();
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
		Comparator<IGiKbRuleTypeObj> cmp = new Comparator<IGiKbRuleTypeObj>() {
			public int compare( IGiKbRuleTypeObj lhs, IGiKbRuleTypeObj rhs ) {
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
	public IGiKbRuleTypeObj readRuleTypeByIdIdx( short Id )
	{
		return( readRuleTypeByIdIdx( Id,
			false ) );
	}

	@Override
	public IGiKbRuleTypeObj readRuleTypeByIdIdx( short Id, boolean forceRead )
	{
		IGiKbRuleTypeObj obj = readRuleType( Id, forceRead );
		return( obj );
	}

	@Override
	public IGiKbRuleTypeObj readRuleTypeByNameIdx( String Name )
	{
		return( readRuleTypeByNameIdx( Name,
			false ) );
	}

	@Override
	public IGiKbRuleTypeObj readRuleTypeByNameIdx( String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbRuleTypeByNameIdxKey,
				IGiKbRuleTypeObj >();
		}
		IGiKbRuleTypeByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleType().newByNameIdxKey();
		key.setRequiredName( Name );
		IGiKbRuleTypeObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IGiKbRuleType rec = schema.getGiKbBackingStore().getTableRuleType().readDerivedByNameIdx( null,
				Name );
			if( rec != null ) {
				obj = schema.getRuleTypeTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbRuleTypeObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbRuleTypeObj readCachedRuleTypeByIdIdx( short Id )
	{
		IGiKbRuleTypeObj obj = null;
		obj = readCachedRuleType( Id );
		return( obj );
	}

	@Override
	public IGiKbRuleTypeObj readCachedRuleTypeByNameIdx( String Name )
	{
		IGiKbRuleTypeObj obj = null;
		IGiKbRuleTypeByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleType().newByNameIdxKey();
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IGiKbRuleTypeObj> valIter = members.values().iterator();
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
			Iterator<IGiKbRuleTypeObj> valIter = members.values().iterator();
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
	public void deepDisposeRuleTypeByIdIdx( short Id )
	{
		IGiKbRuleTypeObj obj = readCachedRuleTypeByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeRuleTypeByNameIdx( String Name )
	{
		IGiKbRuleTypeObj obj = readCachedRuleTypeByNameIdx( Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbRuleTypeObj updateRuleType( IGiKbRuleTypeObj Obj ) {
		IGiKbRuleTypeObj obj = Obj;
		schema.getGiKbBackingStore().getTableRuleType().updateRuleType( null,
			Obj.getRuleTypeRec() );
		obj = (IGiKbRuleTypeObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteRuleType( IGiKbRuleTypeObj Obj ) {
		IGiKbRuleTypeObj obj = Obj;
		schema.getGiKbBackingStore().getTableRuleType().deleteRuleType( null,
			obj.getRuleTypeRec() );
		Obj.forget();
	}

	@Override
	public void deleteRuleTypeByIdIdx( short Id )
	{
		IGiKbRuleTypeObj obj = readRuleType(Id);
		if( obj != null ) {
			IGiKbRuleTypeEditObj editObj = (IGiKbRuleTypeEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbRuleTypeEditObj)obj.beginEdit();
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
		deepDisposeRuleTypeByIdIdx( Id );
	}

	@Override
	public void deleteRuleTypeByNameIdx( String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbRuleTypeByNameIdxKey,
				IGiKbRuleTypeObj >();
		}
		IGiKbRuleTypeByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleType().newByNameIdxKey();
		key.setRequiredName( Name );
		IGiKbRuleTypeObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getGiKbBackingStore().getTableRuleType().deleteRuleTypeByNameIdx( null,
				Name );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableRuleType().deleteRuleTypeByNameIdx( null,
				Name );
		}
		deepDisposeRuleTypeByNameIdx( Name );
	}
}
