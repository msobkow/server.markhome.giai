
// Description: Java 25 in-memory RAM DbIO implementation for DefClass.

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

package server.markhome.giai.v1_1.gikb.gikbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	GiKbRamDefClassTable in-memory RAM DbIO implementation
 *	for DefClass.
 */
public class GiKbRamDefClassTable
	implements IGiKbDefClassTable
{
	private IGiKbSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				GiKbBuffDefClass > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				GiKbBuffDefClass >();
	private Map< GiKbBuffDefClassByNameIdxKey,
			GiKbBuffDefClass > dictByNameIdx
		= new HashMap< GiKbBuffDefClassByNameIdxKey,
			GiKbBuffDefClass >();
	private Map< GiKbBuffDefClassByBaseIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffDefClass >> dictByBaseIdx
		= new HashMap< GiKbBuffDefClassByBaseIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffDefClass >>();

	public GiKbRamDefClassTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffDefClass ensureRec(IGiKbDefClass rec) {
		return (((GiKbBuffDefClassFactoryService)(schema.getGiKbBuffFactory().getFactoryDefClass())).ensureRec(rec));
	}

	@Override
	public IGiKbDefClass createDefClass( IGiKbAuthorization Authorization,
		IGiKbDefClass iBuff )
	{
		final String S_ProcName = "createDefClass";
		
		GiKbBuffDefClass Buff = (GiKbBuffDefClass)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextDefClassIdGen();
		Buff.setRequiredId( pkey );
		GiKbBuffDefClassByNameIdxKey keyNameIdx = (GiKbBuffDefClassByNameIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByNameIdxKey();
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		GiKbBuffDefClassByBaseIdxKey keyBaseIdx = (GiKbBuffDefClassByBaseIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByBaseIdxKey();
		keyBaseIdx.setOptionalBaseId( Buff.getOptionalBaseId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"DefClassName",
				"DefClassName",
				keyNameIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffDefClass > subdictBaseIdx;
		if( dictByBaseIdx.containsKey( keyBaseIdx ) ) {
			subdictBaseIdx = dictByBaseIdx.get( keyBaseIdx );
		}
		else {
			subdictBaseIdx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffDefClass >();
			dictByBaseIdx.put( keyBaseIdx, subdictBaseIdx );
		}
		subdictBaseIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbDefClass.CLASS_CODE) {
				GiKbBuffDefClass retbuff = ((GiKbBuffDefClass)(schema.getGiKbBuffFactory().getFactoryDefClass().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbDefClass readDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamDefClass.readDerived";
		IGiKbDefClass buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbDefClass lockDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamDefClass.lockDerived";
		IGiKbDefClass buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbDefClass[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamDefClass.readAllDerived";
		IGiKbDefClass[] retList = new IGiKbDefClass[ dictByPKey.values().size() ];
		Iterator< GiKbBuffDefClass > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbDefClass readDerivedByNameIdx( IGiKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "GiKbRamDefClass.readDerivedByNameIdx";
		GiKbBuffDefClassByNameIdxKey key = (GiKbBuffDefClassByNameIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByNameIdxKey();

		key.setRequiredName( Name );
		IGiKbDefClass buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbDefClass[] readDerivedByBaseIdx( IGiKbAuthorization Authorization,
		Short BaseId )
	{
		final String S_ProcName = "GiKbRamDefClass.readDerivedByBaseIdx";
		GiKbBuffDefClassByBaseIdxKey key = (GiKbBuffDefClassByBaseIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByBaseIdxKey();

		key.setOptionalBaseId( BaseId );
		IGiKbDefClass[] recArray;
		if( dictByBaseIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffDefClass > subdictBaseIdx
				= dictByBaseIdx.get( key );
			recArray = new IGiKbDefClass[ subdictBaseIdx.size() ];
			Iterator< GiKbBuffDefClass > iter = subdictBaseIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffDefClass > subdictBaseIdx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffDefClass >();
			dictByBaseIdx.put( key, subdictBaseIdx );
			recArray = new IGiKbDefClass[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbDefClass readDerivedByIdIdx( IGiKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "GiKbRamDefClass.readDerivedByIdIdx() ";
		IGiKbDefClass buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbDefClass readRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamDefClass.readRec";
		IGiKbDefClass buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbDefClass.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbDefClass lockRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbDefClass buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbDefClass.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbDefClass[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamDefClass.readAllRec";
		IGiKbDefClass buff;
		ArrayList<IGiKbDefClass> filteredList = new ArrayList<IGiKbDefClass>();
		IGiKbDefClass[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbDefClass.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbDefClass[0] ) );
	}

	@Override
	public IGiKbDefClass readRecByIdIdx( IGiKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "GiKbRamDefClass.readRecByIdIdx() ";
		IGiKbDefClass buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbDefClass.CLASS_CODE ) ) {
			return( (IGiKbDefClass)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbDefClass readRecByNameIdx( IGiKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "GiKbRamDefClass.readRecByNameIdx() ";
		IGiKbDefClass buff = readDerivedByNameIdx( Authorization,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbDefClass.CLASS_CODE ) ) {
			return( (IGiKbDefClass)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbDefClass[] readRecByBaseIdx( IGiKbAuthorization Authorization,
		Short BaseId )
	{
		final String S_ProcName = "GiKbRamDefClass.readRecByBaseIdx() ";
		IGiKbDefClass buff;
		ArrayList<IGiKbDefClass> filteredList = new ArrayList<IGiKbDefClass>();
		IGiKbDefClass[] buffList = readDerivedByBaseIdx( Authorization,
			BaseId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbDefClass.CLASS_CODE ) ) {
				filteredList.add( (IGiKbDefClass)buff );
			}
		}
		return( filteredList.toArray( new IGiKbDefClass[0] ) );
	}

	public IGiKbDefClass updateDefClass( IGiKbAuthorization Authorization,
		IGiKbDefClass iBuff )
	{
		GiKbBuffDefClass Buff = (GiKbBuffDefClass)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		GiKbBuffDefClass existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateDefClass",
				"Existing record not found",
				"Existing record not found",
				"DefClass",
				"DefClass",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateDefClass",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffDefClassByNameIdxKey existingKeyNameIdx = (GiKbBuffDefClassByNameIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByNameIdxKey();
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffDefClassByNameIdxKey newKeyNameIdx = (GiKbBuffDefClassByNameIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByNameIdxKey();
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		GiKbBuffDefClassByBaseIdxKey existingKeyBaseIdx = (GiKbBuffDefClassByBaseIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByBaseIdxKey();
		existingKeyBaseIdx.setOptionalBaseId( existing.getOptionalBaseId() );

		GiKbBuffDefClassByBaseIdxKey newKeyBaseIdx = (GiKbBuffDefClassByBaseIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByBaseIdxKey();
		newKeyBaseIdx.setOptionalBaseId( Buff.getOptionalBaseId() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateDefClass",
					"DefClassName",
					"DefClassName",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, GiKbBuffDefClass > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		subdict = dictByBaseIdx.get( existingKeyBaseIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByBaseIdx.containsKey( newKeyBaseIdx ) ) {
			subdict = dictByBaseIdx.get( newKeyBaseIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffDefClass >();
			dictByBaseIdx.put( newKeyBaseIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteDefClass( IGiKbAuthorization Authorization,
		IGiKbDefClass iBuff )
	{
		final String S_ProcName = "GiKbRamDefClassTable.deleteDefClass() ";
		GiKbBuffDefClass Buff = (GiKbBuffDefClass)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		GiKbBuffDefClass existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteDefClass",
				pkey );
		}
		GiKbBuffDefClassByNameIdxKey keyNameIdx = (GiKbBuffDefClassByNameIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffDefClassByBaseIdxKey keyBaseIdx = (GiKbBuffDefClassByBaseIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByBaseIdxKey();
		keyBaseIdx.setOptionalBaseId( existing.getOptionalBaseId() );

		// Validate reverse foreign keys

		if( schema.getTableGenItem().readDerivedByGenDefIdx( Authorization,
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteDefClass",
				"Lookup",
				"Lookup",
				"GenDef",
				"GenDef",
				"GenItem",
				"GenItem",
				pkey );
		}

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, GiKbBuffDefClass > subdict;

		dictByPKey.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

		subdict = dictByBaseIdx.get( keyBaseIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteDefClassByIdIdx( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffDefClass cur;
		LinkedList<GiKbBuffDefClass> matchSet = new LinkedList<GiKbBuffDefClass>();
		Iterator<GiKbBuffDefClass> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffDefClass> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffDefClass)(schema.getTableDefClass().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDefClass( Authorization, cur );
		}
	}

	@Override
	public void deleteDefClassByNameIdx( IGiKbAuthorization Authorization,
		String argName )
	{
		GiKbBuffDefClassByNameIdxKey key = (GiKbBuffDefClassByNameIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByNameIdxKey();
		key.setRequiredName( argName );
		deleteDefClassByNameIdx( Authorization, key );
	}

	@Override
	public void deleteDefClassByNameIdx( IGiKbAuthorization Authorization,
		IGiKbDefClassByNameIdxKey argKey )
	{
		GiKbBuffDefClass cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffDefClass> matchSet = new LinkedList<GiKbBuffDefClass>();
		Iterator<GiKbBuffDefClass> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffDefClass> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffDefClass)(schema.getTableDefClass().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDefClass( Authorization, cur );
		}
	}

	@Override
	public void deleteDefClassByBaseIdx( IGiKbAuthorization Authorization,
		Short argBaseId )
	{
		GiKbBuffDefClassByBaseIdxKey key = (GiKbBuffDefClassByBaseIdxKey)schema.getGiKbBuffFactory().getFactoryDefClass().newByBaseIdxKey();
		key.setOptionalBaseId( argBaseId );
		deleteDefClassByBaseIdx( Authorization, key );
	}

	@Override
	public void deleteDefClassByBaseIdx( IGiKbAuthorization Authorization,
		IGiKbDefClassByBaseIdxKey argKey )
	{
		GiKbBuffDefClass cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalBaseId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffDefClass> matchSet = new LinkedList<GiKbBuffDefClass>();
		Iterator<GiKbBuffDefClass> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffDefClass> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffDefClass)(schema.getTableDefClass().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDefClass( Authorization, cur );
		}
	}
}
